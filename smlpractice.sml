fun f(n) = if n = true then 0 else 1;

fun sum [] = 0 
  | sum(x::xs) = x + sum xs;

fun fact 0 = 1 
  | fact(n) = n * fact(n-1); 

fun len([]) = 0
  |len(h::t) = 1 + length(t);

fun fib(x) =
if x = 0 then 0 
else if x = 1 then 1
else fib(x-1)+fib(x-2); 

fun sfib(n) = 
if n = 0 orelse n = 1
then n 
else sfib(n-1) + sfib(n-2);


(**Write a function that computes the sum of the first n numbers in a recursive way 

# Type of sum : T1 -> T2
# T1 is the type of n (sum of the first n numbers) so int
# T2 is the type of the result so int
# int -> int **)

fun lsum(n) = if n = 0 then 0 
else n + lsum(n-1);

val it = [1,2,3];

val it = (5,(2.3,4));

hd;
hd([1,2,3]);

fun gcd(m,n)=
if m = n then n
else if m> n then gcd (m-n,n)
else gcd(m,n-m); 

(** runs gcd twice, once gcd(12,30) -> gcd(12,18) -> gcd(12,18-12) = 6 **)

gcd(12,30);

val it = "nine" : string;

val it = [1,2] @ [3];

(** @ means add to list**)

