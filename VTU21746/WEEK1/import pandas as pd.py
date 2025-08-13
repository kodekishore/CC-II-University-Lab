import pandas as pd

def candidate_elimination(df, target):
    attrs = list(df.columns)
    attrs.remove(target)
    
    # Initialize
    G = [['?' for _ in attrs]]         # Most general hypothesis
    S = [['∅' for _ in attrs]]         # Most specific hypothesis
    
    def more_general(h1, h2):
        for x, y in zip(h1, h2):
            if x != '?' and x != y:
                return False
        return True
    
    for index, row in df.iterrows():
        x = list(row[attrs])
        label = row[target]
        
        if label == 'Yes':
            # Remove from G any hypothesis inconsistent with x
            G = [g for g in G if more_general(g, x)]
            
            # For each hypothesis s in S, generalize if needed
            for i in range(len(S)):
                s = S[i]
                if not more_general(s, x):
                    for j in range(len(s)):
                        if s[j] == '∅':
                            s[j] = x[j]
                        elif s[j] != x[j]:
                            s[j] = '?'
                    S[i] = s
                    
        else:  # label == 'No'
            # Remove from S any hypothesis that covers x
            S = [s for s in S if not more_general(s, x)]
            
            # Specialize G to exclude x
            new_G = []
            for g in G:
                if more_general(g, x):
                    for i in range(len(g)):
                        if g[i] == '?':
                            for val in df[attrs[i]].unique():
                                if val != x[i]:
                                    new_h = g.copy()
                                    new_h[i] = val
                                    new_G.append(new_h)
                else:
                    new_G.append(g)
            G = new_G
    
    return S, G

# Example DataFrame
data = {
    'Sky': ['Sunny', 'Sunny', 'Rainy', 'Sunny'],
    'AirTemp': ['Warm', 'Warm', 'Cold', 'Warm'],
    'Humidity': ['Normal', 'High', 'High', 'High'],
    'Wind': ['Strong', 'Strong', 'Strong', 'Strong'],
    'Water': ['Warm', 'Warm', 'Warm', 'Cool'],
    'Forecast': ['Same', 'Same', 'Change', 'Change'],
    'EnjoySport': ['Yes', 'Yes', 'No', 'Yes']
}

df = pd.DataFrame(data)

S, G = candidate_elimination(df, 'EnjoySport')

print("Specific boundary S:")
for s in S:
    print(s)

print("\nGeneral boundary G:")
for g in G:
    print(g)