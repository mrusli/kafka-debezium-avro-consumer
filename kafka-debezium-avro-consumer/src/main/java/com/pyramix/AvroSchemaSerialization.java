package com.pyramix;

import java.io.File;
import java.io.IOException;

import org.apache.avro.Schema;
import org.apache.avro.file.DataFileWriter;
import org.apache.avro.generic.GenericData;
import org.apache.avro.generic.GenericDatumWriter;
import org.apache.avro.generic.GenericRecord;
import org.apache.avro.io.DatumWriter;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AvroSchemaSerialization {

	public static void main(String[] args) throws IOException {
		Schema schema = new Schema.Parser().parse(new File("src/main/resources/avro/schema/auth_user-key.avsc"));
		GenericRecord user = new GenericData.Record(schema);
		
		user.put("id", 1);
		
	    // Serialize to file
	    DatumWriter<GenericRecord> writer = new GenericDatumWriter<>(schema);
	    DataFileWriter<GenericRecord> dataFileWriter = new DataFileWriter<>(writer);
	    dataFileWriter.create(schema, new File("src/main/resources/avro/out/auth_user-key.avro"));
	    dataFileWriter.append(user);
	    dataFileWriter.close();
	    
	    log.info("Serialization completed");
	}

}
