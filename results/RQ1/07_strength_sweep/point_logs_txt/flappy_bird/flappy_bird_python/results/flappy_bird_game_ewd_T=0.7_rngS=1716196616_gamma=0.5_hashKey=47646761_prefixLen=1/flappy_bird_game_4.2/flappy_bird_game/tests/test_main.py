"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game mechanics
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Store initial velocity
    initial_vy = bird.vy
    
    # Apply flap
    bird.flap()
    
    # Velocity should increase by flap_impulse (default -8.0)
    assert bird.vy == initial_vy + (-8.0)


def test_bird_apply_gravity():
    """Test that Bird apply_gravity increases velocity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 5.0
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase by gravity
    assert bird.vy == 5.0 + 0.5


def test_bird_update_position():
    """Test that Bird update_position updates x,y correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.x == 100
    assert bird.y == 300 + 5.0


def test_bird_bounds():
    """Test that Bird bounds returns correct tuple."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 100 + 30
    assert bottom == 300 + 20


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe move reduces x position correctly."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-2.0)
    
    # Position should decrease by dx
    assert pipe.x == 300 - 2.0


def test_pipe_gap_bounds():
    """Test that Pipe gap_bounds returns correct tuple."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 200 + 150


def test_pipe_body_regions():
    """Test that Pipe body_regions returns correct tuples."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rectangle (from top to gap_top)
    expected_upper = (300, 0, 300 + 50, 200)
    assert upper_rect == expected_upper
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    expected_lower = (300, 200 + 150, 300 + 50, 600)
    assert lower_rect == expected_lower


def test_collision_boundary_detection():
    """Test that bird_hits_boundary detects collisions with world boundaries."""
    # Bird hitting bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird not hitting boundaries
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False


def test_collision_pipe_detection():
    """Test that bird_hits_pipe detects collisions with pipes."""
    # Create bird and pipe
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=200, gap_size=150)
    
    # Bird should hit upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird above pipe
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Move bird below pipe
    bird.y = 400
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_step_without_pipes():
    """Test Game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['score'] == 0
    assert initial_state['game_over'] is False
    assert initial_state['completed'] is False
    
    # Step game
    game.step()
    
    # State should be unchanged
    state_after_step = game.get_state()
    assert state_after_step['score'] == 0
    assert state_after_step['game_over'] is False
    assert state_after_step['completed'] is False


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    added_pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Verify pipe was added
    assert len(game.pipes) == 1
    assert game.pipes[0] is added_pipe
    assert added_pipe.x == 300
    assert added_pipe.width == 50
    assert added_pipe.gap_y == 200
    assert added_pipe.gap_size == 150


def test_game_flap():
    """Test Game flap method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial bird velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Bird velocity should have changed
    assert game.bird.vy == initial_vy + (-8.0)


def test_game_step_with_collision():
    """Test Game step when bird collides with boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600
    
    # Step game
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_reset():
    """Test Game reset method restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Modify game state
    game.bird.y = 500
    game.bird.vy = 10.0
    game.score = 5
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Reset game
    game.reset()
    
    # Verify reset conditions
    assert game.bird.y == 300  # Default bird y position
    assert game.bird.vy == 0   # Default bird velocity
    assert game.score == 0     # Score reset
    assert len(game.pipes) == 0  # Pipes cleared
    assert game.state == "running"  # Game state reset


def test_game_scoring():
    """Test Game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 220  # Past pipe edge
    
    # Step game to trigger scoring check
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert game.pipes[0].scored is True