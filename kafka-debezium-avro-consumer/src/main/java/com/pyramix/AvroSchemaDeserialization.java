package com.pyramix;

import java.io.File;
import java.io.IOException;

import org.apache.avro.Schema;
import org.apache.avro.file.DataFileReader;
import org.apache.avro.generic.GenericDatumReader;
import org.apache.avro.generic.GenericRecord;
import org.apache.avro.io.DatumReader;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AvroSchemaDeserialization {

	public static void main(String[] args) throws IOException {
	  // Parse the schema
	  Schema schema = new Schema.Parser().parse(new File("src/main/resources/avro/schema/auth_user-key.avsc"));
	  
	  // Open the Avro file (deserialize)
	  File avroFile = new File("src/main/resources/avro/out/auth_user-key.avro");
	  DatumReader<GenericRecord> datumReader = new GenericDatumReader<>(schema);
	  DataFileReader<GenericRecord> dataFileReader = new DataFileReader<>(avroFile, datumReader);

	  // Create a record object to hold the deserialized data
	  GenericRecord user = null;
	  
	  // Read the file and deserialize each record
	  while (dataFileReader.hasNext()) {
	    // Reuse object by passing it to the next method
	    user = dataFileReader.next(user);
	    log.info(user.toString());
	  }
	  
	  // Close the reader
	  dataFileReader.close();	  
	}

}
