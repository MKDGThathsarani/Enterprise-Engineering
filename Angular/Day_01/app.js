const calservice = require('./services/cal-services.js'); //mehema thama vena js file ekaka ekak  ekata import karanna puluwan. mehema karana eka node js eke module system ekak.
//meken thama ara specific function ekak import karanna puluwan. mehema karana eka destructuring assignment ekak use karala karanna puluwan.
const {sum} = require('./services/cal-services.js');

console.log(calservice);
console.log(sum(10, 20));