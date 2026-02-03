package com.jcgomis.kafkasreamapi.config;

import com.jcgomis.kafkasreamapi.topology.BankBalanceTopology;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KafkaStreams;
import org.apache.kafka.streams.StreamsConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;
import java.util.stream.Stream;

@Configuration
public class StreamConfiguration {

    public static Properties getConfiguration(){

        Properties props = new Properties();

        props.put(StreamsConfig.APPLICATION_ID_CONFIG, "bank-balance");
        props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG,"localhost:29092");
        props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.String().getClass());
        props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.String().getClass());
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,"earliest");
        props.put(StreamsConfig.STATESTORE_CACHE_MAX_BYTES_CONFIG,0);

        return props;
    }
    @Bean
    public KafkaStreams kafkaStreams(){

        var configuration = StreamConfiguration.getConfiguration();
        var topology = BankBalanceTopology.buildTopology();
        var kafkaStreams = new KafkaStreams(topology, configuration);

        kafkaStreams.start();
        Runtime.getRuntime().addShutdownHook(new Thread(kafkaStreams::close));

        return kafkaStreams;

    }


}
