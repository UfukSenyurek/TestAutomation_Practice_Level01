package com.GLOBAL_METHOD;

public class DO_ACTION_FILL_FIELD {
}

/*
     Proposition 6: (DO_ACTION_FILL_FIELD)
     A Global method will accept 3 parameters (string xPath,string fillingValue,bool isAdditive )
     The  method will first declare an empty local string 'fieldValue'
     Will get the current value from the page field using the xpath will save it to fieldValue
     Declare an empty local bool 'ResetField default is true, ' if the field were empty set 'ResetField' to false
     if the third bool parameter value 'isAdditive' =  false will set 'fieldValue' with the 'fillingValue'
     if the third bool parameter value 'isAdditive' =  true will add 'fillingValue' end to end of 'fieldValue' variable
     if the 'ResetField' = true reset the page field
     Method will sendkeys to the page field selected by the 'xPath' the 'fieldValue' will be used for filling
     Method will check the field to see if its eques to 'fieldValue' if not will throw an error

 */
