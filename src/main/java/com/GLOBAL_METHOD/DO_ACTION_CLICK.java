package com.GLOBAL_METHOD;

public class DO_ACTION_CLICK {
}

/*
Proposition 4: (DO_ACTION_CLICK)
     A Global method to the do a click action on a given Xpath info and check intended result
     It should use 'CHECK_LOADING_PAGE' and 'CHECK_STATE_PAGE' method in itself for confirming of
     click actions results
     note: it should selectively do so the use-cases of CHECK methods should be optional by parameters
     Example: if the click action is intended to create a page it should use
     'CHECK_LOADING_PAGE' and 'CHECK_STATE_PAGE' but if it's not a button for opening a new page it should only use
     'CHECK_STATE_PAGE' the 'CHECK_UNWANTED' methods use should be optional as well

 */