"""
Minimal headless demonstration of the Flappy Bird game logic.
This file serves as the runtime entrypoint and shows deterministic
state transitions without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic game simulation."""
    # Initialize game with standard dimensions
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at fixed positions for deterministic test
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Simulate several steps
    for step in range(20):
        # Occasionally flap to demonstrate vertical movement
        if step % 7 == 0:
            game.flap()
            
        game.step()
        state = game.get_state()
        print(f"Step {step}: {state}")
        
        # Stop early if game is over
        if state['game_over']:
            print("Game Over!")
            break
    
    print("Final score:", game.get_state()['score'])
    print("Simulation complete.")


if __name__ == "__main__":
    main()