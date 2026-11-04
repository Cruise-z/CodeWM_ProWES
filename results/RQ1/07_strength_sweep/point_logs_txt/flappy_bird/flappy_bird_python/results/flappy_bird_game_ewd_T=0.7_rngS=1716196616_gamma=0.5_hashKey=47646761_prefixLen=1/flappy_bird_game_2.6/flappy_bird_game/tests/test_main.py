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
    """Test that Bird update_position updates position correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial position and velocity
    bird.y = 200
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Position should change by velocity
    assert bird.y == 200 + 5.0


def test_bird_bounds():
    """Test that Bird bounds returns correct rectangle coordinates."""
    bird = Bird(x=100, y=200, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 200
    assert right == 130
    assert bottom == 220


def test_bird_reset():
    """Test that Bird reset restores initial position."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Move the bird
    bird.x = 150
    bird.y = 350
    bird.vy = 5.0
    
    # Reset
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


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
    
    assert pipe.x == 300 - 2.0


def test_pipe_gap_bounds():
    """Test that Pipe gap_bounds returns correct gap boundaries."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 200 + 150


def test_pipe_body_regions():
    """Test that Pipe body_regions returns correct pipe body rectangles."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rectangle (from top to gap_top)
    assert upper_rect == (300, 0, 350, 200)
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    assert lower_rect == (300, 350, 350, 600)


def test_collision_bird_boundary_top():
    """Test that bird_hits_boundary detects collision with top boundary."""
    bird = Bird(x=100, y=0, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_boundary_bottom():
    """Test that bird_hits_boundary detects collision with bottom boundary."""
    bird = Bird(x=100, y=600, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_boundary_no_collision():
    """Test that bird_hits_boundary does not detect collision when bird is within boundaries."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_pipe_upper():
    """Test that bird_hits_pipe detects collision with upper pipe region."""
    bird = Bird(x=320, y=150, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_lower():
    """Test that bird_hits_pipe detects collision with lower pipe region."""
    bird = Bird(x=320, y=370, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_no_collision():
    """Test that bird_hits_pipe does not detect collision when bird is not touching pipe."""
    bird = Bird(x=370, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_add_pipe():
    """Test that Game correctly adds pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test that Game step works correctly without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['score'] == 0
    assert initial_state['game_over'] is False
    assert initial_state['completed'] is False
    
    # Step the game
    game.step()
    
    # State should be unchanged
    state = game.get_state()
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert len(game.pipes) == 1
    assert game.pipes[0].x == 298  # moved by pipe_speed


def test_game_step_with_boundary_collision():
    """Test that Game correctly handles boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Position bird at boundary
    game.bird.y = 600  # Bottom boundary
    game.bird.vy = 0   # No vertical velocity
    
    # Step the game
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_step_with_pipe_collision():
    """Test that Game correctly handles pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will collide with bird
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 320
    game.bird.y = 150  # Upper pipe region
    
    # Step the game
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test that Game correctly handles scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird just after pipe
    game.bird.x = 340  # After the pipe's trailing edge
    
    # Step the game
    game.step()
    
    # Score should increase
    state = game.get_state()
    assert state['score'] == 1
    assert game.pipes[0].scored is True


def test_game_flap():
    """Test that Game flap correctly applies flap to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should increase by flap_impulse
    assert game.bird.vy == initial_vy + (-8.0)


def test_game_reset():
    """Test that Game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Modify game state
    game.score = 5
    game.state = "game_over"
    game.bird.x = 150
    game.bird.y = 350
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Reset
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == "running"
    assert game.bird.x == 100  # Default bird start position
    assert game.bird.y == 300  # Default bird start position
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False