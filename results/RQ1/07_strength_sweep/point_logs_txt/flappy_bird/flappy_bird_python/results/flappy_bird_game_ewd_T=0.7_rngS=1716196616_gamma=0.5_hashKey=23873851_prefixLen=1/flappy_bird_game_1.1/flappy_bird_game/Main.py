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
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=700, width=60, gap_y=250, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate gameplay
    for step in range(20):
        # Occasionally flap to show bird movement
        if step % 5 == 0:
            game.flap()
        
        game.step()
        state = game.get_state()
        print(f"Step {step}: Score={state['score']}, State={state['state']}")
        
        # Check if game is over
        if state['state'] in ('game_over', 'completed'):
            print("Game ended!")
            break
    
    print("Final state:", game.get_state())


if __name__ == "__main__":
    main()