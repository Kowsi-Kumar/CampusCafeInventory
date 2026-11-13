1. What did you predict for Warmup.java, and what did it actually print? Explain the lines that surprised you.

The output that I predicted was:

1. 7 5.0 127 
2. "Two"
   "Three"

The actual output was:

1. 7 5.0 -126
2. "Two"
   "Three"

   
I predicted the byte casting would truncate the bits to form the highest range in byte memory.


2. What is the difference between the static variable totalProducts and the instance variable name?

static variable are class level variables, available for all the objects
any updates made by one object will be reflected when other objects access it, its like global access.
instance variables are object level variables, these variables get initialized each time the new objects are created,
its scope is limited to object

3. Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?

we write (int) whenever we are force fully casting the data types
especially from bigger data types to smaller one 
the decimal part will be removed and rounded off to nearest value. 
