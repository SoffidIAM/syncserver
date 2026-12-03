package com.soffid.iam.sync.service.server;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.dom4j.Attribute;
import org.dom4j.Element;

public class Compile5 extends Compile4 {
    @Override
    public int getVersion() {
        return 5;
    }
    
	protected void doCompileApplication(Element javaApplication, DataOutputStream out) throws IOException {
		out.write('J');
		Attribute name = javaApplication.attribute("cmdLine"); 
		if (name != null)
		{
			out.write('N');
			out.write(name.getValue().getBytes("UTF-8"));
			out.write(0);
		}
		Attribute record = javaApplication.attribute("record"); 
		if (record != null)
		{
			out.write('R');
			out.write(record.getValue().getBytes("UTF-8"));
			out.write(0);
		}
		out.write(0);
		List components = javaApplication.elements();
		out.writeInt (components.size());
		for (Iterator it = components.iterator(); it.hasNext(); )
		{
			Element component = (Element) it.next();
			if ("Component".equals(component.getName()))
			{
				doCompileComponent (component, out);
			} 
			else 
			{
				throw new IOException ("Unknown tag "+javaApplication.getName());
			}
		}
	}


}
