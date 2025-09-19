package Model;

import org.springframework.stereotype.Component;

@Component
public class Message {

      public String coinName;
      public double currentPrice;
      public long tradeVolume;
      public double intradayHighPrice;
      public double marketCap;

    public Message(String coinName, double currentPrice, long tradeVolume, double intradayHighPrice, double marketCap) {
        this.coinName = coinName;
        this.currentPrice = currentPrice;
        this.tradeVolume = tradeVolume;
        this.intradayHighPrice = intradayHighPrice;
        this.marketCap = marketCap;
    }

    @Override
    public String toString() {
        return "Message{" +
                "coinName='" + coinName + '\'' +
                ", currentPrice=" + currentPrice +
                ", tradeVolume=" + tradeVolume +
                ", intradayHighPrice=" + intradayHighPrice +
                ", marketCap=" + marketCap +
                '}';
    }
}
