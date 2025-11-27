import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from '../services/auth.service';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const authService = inject(AuthService);
  const exclude_array = ['/login', '/register', '/verifyEmail'];

  // Fonction pour vérifier si l'URL doit être exclue
  const toExclude = (url: string): boolean => {
    return exclude_array.some(exclude => url.search(exclude) !== -1);
  };

  // Tester s'il ne s'agit pas d'une URL à exclure
  if (!toExclude(req.url)) {
    let jwt = authService.getToken();

    // Si le token existe, l'ajouter à la requête
    if (jwt) {
      let reqWithToken = req.clone({
        setHeaders: { Authorization: jwt }
      });

      console.log('🔑 Token ajouté à la requête:', jwt.substring(0, 20) + '...');
      return next(reqWithToken);
    }
  }

  return next(req);
};
