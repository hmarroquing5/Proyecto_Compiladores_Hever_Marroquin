grammar HomeScript;

// Regla raíz
program   : statement+ ;

statement : assignment
          | actionCall
          | ifStatement ;

assignment  : ID '=' expression ';' ;
actionCall : ID '(' expression ')' ';' ;

ifStatement : 'si' condition 'entonces' statement ;

condition   : expression op expression ;

expression  : ID | INT ;

op          : '==' | '!=' | '<' | '>' | '<=' | '>=' ;

ID       : [a-zA-Z_][a-zA-Z0-9_]* ;
INT      : [0-9]+ ;
WS       : [ \t\r\n]+ -> skip ;