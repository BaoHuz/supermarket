import os
import re

# Define controllers và template paths
controllers = [
    ("CategoriesController", "categories"),
    ("EmployeesController", "employees"),
    ("InventoryController", "inventory"),
    ("InvoicesController", "invoices"),
    ("ReturnsController", "returns"),
    ("POSController", "pos"),
]

base_path = r"c:\Users\Admin\Downloads\market\supermarket\src\main\resources\templates"

# Update all templates
for _, folder in controllers:
    folder_path = os.path.join(base_path, folder)
    if os.path.exists(folder_path):
        for filename in os.listdir(folder_path):
            if filename.endswith('.html'):
                filepath = os.path.join(folder_path, filename)
                try:
                    with open(filepath, 'r', encoding='utf-8') as f:
                        content = f.read()
                    
                    # Replace sidebar call
                    new_content = content.replace(
                        'th:replace="~{shared/layout :: sidebar}"',
                        'th:replace="~{shared/layout :: sidebar(${activePage})}"'
                    )
                    
                    if new_content != content:
                        with open(filepath, 'w', encoding='utf-8') as f:
                            f.write(new_content)
                        print(f"Updated: {filepath}")
                except Exception as e:
                    print(f"Error updating {filepath}: {e}")

print("\nDone updating templates!")
