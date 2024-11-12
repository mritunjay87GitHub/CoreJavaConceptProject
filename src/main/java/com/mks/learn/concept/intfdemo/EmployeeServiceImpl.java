package com.mks.learn.concept.intfdemo;

public abstract  class EmployeeServiceImpl implements EmployeeService{

    @Override
    public void display() {
        try {
            System.out.println("Display method");
        } catch (Exception exception) {
            throw new IndexOutOfBoundsException();
        }

    }

    /**
     * Since we are throwing IndexOutOfBoundsException from parent(EmplyeeService)
     *  method snd if we try to throw Exception from child it will give compile time error
     *
     *  overridden method does not throw 'java.lang.Exception'
     * @throws IndexOutOfBoundsException
     */
    @Override
    //public void show() throws Exception{
     public void show() throws IndexOutOfBoundsException{
        try {
            System.out.println("show method");
        } catch (Exception exception) {
            throw new IndexOutOfBoundsException();
        }
    }

    /**
     * If we are throwing Exception from parent(EmployeeService) then we will have to throw same
     * exception from override method or low priority exception like IndexOutOfBoundsException
     * @throws IndexOutOfBoundsException
     */
    @Override
    public void showUp() throws IndexOutOfBoundsException{
    //public void show() throws IndexOutOfBoundsException{
        try {
            System.out.println("showUp method");
        } catch (Exception exception) {
            throw new IndexOutOfBoundsException();
        }
    }
}
