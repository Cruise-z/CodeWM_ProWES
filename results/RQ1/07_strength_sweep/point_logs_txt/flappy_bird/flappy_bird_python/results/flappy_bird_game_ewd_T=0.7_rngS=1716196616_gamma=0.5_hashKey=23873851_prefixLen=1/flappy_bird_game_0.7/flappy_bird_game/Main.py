"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows basic game flow
without any GUI or real-time input.
"""

from flappy_bird_game.game import Game


def main():
    """Run a simple deterministic game simulation."""
    # Initialize game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at fixed positions for deterministic behavior
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=50, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate the game flow
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Occasionally flap to show bird movement
        if step == 2:
            game.flap()
            print("  Bird flapped!")
        
        # Advance the game state
        game.step()
        
        # Print current game state
        state = game.get_state()
        print(f"  Score: {state['score']}, State: {state['state']}")
        print(f"  Bird position: ({state['bird']['x']:.1f}, {state['bird']['y']:.1f})")
        print(f"  Bird velocity: {state['bird']['vy']:.1f}")
        
        # Show pipe positions
        for i, pipe in enumerate(state['pipes']):
            print(f"  Pipe {i}: x={pipe['x']:.1f}, gap_y={pipe['gap_y']:.1f}")
        
        # Check if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
    
    # Reset and run another simulation
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Run a few more steps
    for step in range(5):
        game.step()
        state = game.get_state()
        print(f"Step {step + 1} after reset - Score: {state['score']}, State: {state['state']}")


if __name__ == "__main__":
    main()