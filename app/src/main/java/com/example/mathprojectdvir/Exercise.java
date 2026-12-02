package com.example.mathprojectdvir;

import java.util.Random;

public class Exercise {

    private int num1;
    private int num2;
    private int result;
    private boolean isMulti;
    private boolean isTill20;
    private boolean isChallenge;

    public Exercise(){
        isMulti = false;
        isTill20 = false;
        isChallenge = false;
    }

    int randomTil10(){
        Random random = new Random();
        return random.nextInt(10);
    }

    int randomTil20(){
        return randomTil10() + 10;
    }

    int random2DigitNumber(){
        Random random = new Random();
        int result = random.nextInt(100);
        return Math.max(result, 10);
    }

    public void generateMulti(){

        num1 = randomTil10();
        num2 = randomTil10();
        isMulti = true;

    }

    public void generateTill20(){

        num1 = randomTil10();
        num2 = randomTil20();
        isTill20 = true;

    }

    public void generateChallengeNumbers(){

        num1 = randomTil10();
        num2 = random2DigitNumber();
        isChallenge = true;

    }

    // checking whether the user input is correct or not, and in what answer you was right.
    public boolean checkAnswer(int userAnswer) {

        // under the hood, this assign to result the right result by multiplying num1 with num2
        multiply();

        if (result == userAnswer) {
            return true;
        }
        return false;

    }

    public void multiply(){
        result = num1 * num2;
    }

    public int getNum1() {
        return num1;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public int getNum2() {
        return num2;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }

    public int getResult() {
        return result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public boolean isMulti() {
        return isMulti;
    }

    public void setMulti(boolean multi) {
        isMulti = multi;
    }

    public boolean isTill20() {
        return isTill20;
    }

    public void setTill20(boolean till20) {
        isTill20 = till20;
    }

    public boolean isChallenge() {
        return isChallenge;
    }

    public void setChallenge(boolean challenge) {
        isChallenge = challenge;
    }
}
