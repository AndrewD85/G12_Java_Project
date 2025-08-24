package org.currencyExchange.currencies;

import java.text.DecimalFormat;

public abstract class Currency {
    private double kursNBU;
    private double marga = 1.1;
    private DecimalFormat df = new DecimalFormat("0.00");

    public Currency(double kursNBU) {
        this.kursNBU = kursNBU;
        setMarga(marga);
    }

    public double getKursNBU() {
        return kursNBU;
    }

    public void setKursNBU(double kursNBU) {
        this.kursNBU = kursNBU;
    }

    public double getMarga() {
        return marga;
    }

    public void setMarga(double marga) {
        if (this instanceof IRealCurrency) {
            if (((IRealCurrency) this).isFreeConverted()) {
                this.marga = marga;
                System.out.println(getCurrencyName() + " is free converted. Marga was not changed" +
                        " " + "automatically");
            } else {
                this.marga = marga + 0.1;
                System.out.println(getCurrencyName() + " is not free converted");
                System.out.println("So marga was changed. Current marga is " + df.format(this.marga));
            }
        }
            else {
                this.marga = marga + 0.2;
                System.out.println(getCurrencyName() + " is NOT real currency !!!");
                System.out.println("So marga was changed. Current marga is " + df.format(this.marga));
            }
        }


   private double getKursSell() {
        return kursNBU * marga;
   }

   private double getKursBuy() {
        return kursNBU/marga;
   }

   public abstract CurrencyNames getCurrencyName();

    public double exchangeUATToCurrency(int amountOfUAH) {
        double tempResult = amountOfUAH / getKursSell();
        System.out.println(String.format(
                "For %s UAH you get %s %s by kurs %s (marga = %s)"
                , amountOfUAH, df.format(tempResult), getCurrencyName(), df.format(getKursSell()),
                df.format(marga)
        ));
        return tempResult;
        }

        public double exchangeCurrencyToUAT (int amountOfCurrency) {
        double tempResult = amountOfCurrency * getKursBuy();
            System.out.println(String.format(
                    "For %s %s you get %s UAH by kurs %s (marga = %s)",
                    amountOfCurrency, getCurrencyName(), df.format(tempResult), df.format(getKursBuy()),
                    df.format(marga)
            ));
            return tempResult;
        }
    }

