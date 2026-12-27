package com.ehs.app.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.ModelAndView;

import com.ehs.app.bo.BaseResponseBO;
import com.ehs.app.message.IResponseCode;

/**
 * Global exception handler
 *
 * @author Dusan
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * A request that arrives without a required parameter, or with one of the wrong type (e.g.
     * an approver list asked for without ehs_action_autho because the browser session was
     * already empty). Nothing broke on the server: one warning line instead of a full stack
     * trace, and the usual { status_code, message, response } body so the screen can show it.
     */
    @ExceptionHandler({ MissingServletRequestParameterException.class, MethodArgumentTypeMismatchException.class })
    @ResponseBody
    public ResponseEntity<BaseResponseBO> badRequest(final Exception e, final HttpServletRequest request) {
        String parameter = e instanceof MissingServletRequestParameterException
                ? ((MissingServletRequestParameterException) e).getParameterName()
                : ((MethodArgumentTypeMismatchException) e).getName();
        logger.warn("Bad request {} : parameter '{}' missing or invalid", request.getRequestURI(), parameter);

        BaseResponseBO body = new BaseResponseBO();
        body.setStatus_code(IResponseCode.INVALID_DATA);
        body.setMessage("Your session information is missing (" + parameter + "). Please sign in again.");
        body.setResponse(null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(Throwable.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ModelAndView exception(final Throwable throwable, final Model model) {
        logger.error("Exception during execution of SpringSecurity application", throwable);

        ModelAndView modelAndView = new ModelAndView("error");
        String errorMessage = (throwable != null ? throwable.toString() : "Unknown error");
        modelAndView.addObject("errorMessage", errorMessage);
        return modelAndView;
    }

}
