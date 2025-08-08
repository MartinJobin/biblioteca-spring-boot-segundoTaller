import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'curso',
  standalone: true
})
export class CursoPipe implements PipeTransform {

  transform(valor: string): string {
    if (!valor) return '';
    return 'Bienvenido al campus : ' + valor.toUpperCase();
  }

}
