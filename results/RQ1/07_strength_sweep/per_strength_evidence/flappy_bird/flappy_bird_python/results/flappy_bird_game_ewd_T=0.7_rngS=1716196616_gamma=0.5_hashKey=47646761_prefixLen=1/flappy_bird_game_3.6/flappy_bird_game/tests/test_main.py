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


def test_collision_boundary():
    """Test that bird_hits_boundary detects boundary collisions correctly."""
    # Bird above top boundary
    bird = Bird(x=100, y=-10, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird.y = 610
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False


def test_collision_pipe():
    """Test that bird_hits_pipe detects pipe collisions correctly."""
    # Create bird and pipe
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=200, gap_size=150)
    
    # Bird collides with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird to safe area
    bird.y = 500
    
    # Bird should not collide with pipe now
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_add_pipe():
    """Test that Game correctly adds pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    added_pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is added_pipe
    assert added_pipe.x == 300
    assert added_pipe.width == 50
    assert added_pipe.gap_y == 200
    assert added_pipe.gap_size == 150


def test_game_step_without_collision():
    """Test that Game.step() works without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Store initial state
    initial_score = game.score
    initial_state = game.state
    
    # Step game
    game.step()
    
    # Score and state should be unchanged
    assert game.score == initial_score
    assert game.state == initial_state


def test_game_step_with_collision():
    """Test that Game.step() sets game_over on collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Set bird at collision position
    game.bird.x = 100
    game.bird.y = 200
    
    # Step game - should cause collision
    game.step()
    
    # Game should be over and bird should be marked as collided
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_flap():
    """Test that Game.flap() applies flap to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial velocity
    initial_vy = game.bird.vy
    
    # Apply flap through game
    game.flap()
    
    # Bird's velocity should have increased
    assert game.bird.vy == initial_vy + (-8.0)


def test_game_reset():
    """Test that Game.reset() restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and make a move
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.step()
    
    # Modify game state
    game.score = 5
    game.bird.x = 200
    
    # Reset game
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.bird.x == 100  # Default bird start position
    assert game.bird.y == 300  # Default bird start position
    assert game.bird.vy == 0   # Default bird velocity
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_scoring():
    """Test that Game correctly handles scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Set bird to pass the pipe
    game.bird.x = 340  # Past pipe edge
    
    # Step game to trigger scoring check
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert game.pipes[0].scored is True


def test_game_completion():
    """Test that Game sets completed state when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Disable ending when no pipes
    game.end_when_no_pipes = False
    
    # Step game with no pipes
    game.step()
    
    # Game should be running, not completed
    assert game.state == "running"
    
    # Enable ending when no pipes
    game.end_when_no_pipes = True
    
    # Step game with no pipes
    game.step()
    
    # Game should be completed
    assert game.state == "completed"