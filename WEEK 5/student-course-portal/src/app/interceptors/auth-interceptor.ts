import { HttpInterceptorFn } from '@angular/common/http';

// Adds Authorization header to all HTTP requests
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authReq = req.clone({
    setHeaders: {
      Authorization: 'Bearer mock-token-12345'
    }
  });
  console.log('Auth interceptor: Adding token to request', authReq.url);
  return next(authReq);
};