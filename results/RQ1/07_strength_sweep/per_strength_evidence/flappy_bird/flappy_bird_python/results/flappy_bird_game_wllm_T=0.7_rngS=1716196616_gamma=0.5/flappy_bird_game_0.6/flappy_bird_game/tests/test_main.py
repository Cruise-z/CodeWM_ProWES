"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that Game initializes correctly with given parameters."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization_and_reset():
    """Test Bird initialization and reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    
    # Test reset
    bird.reset(x=50, y=200)
    assert bird.x == 50
    assert bird.y == 200
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse is -8.0


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    assert bird.y == 302.0  # 300 + 2.0
    
    # Update again
    bird.update_position()
    assert bird.y == 304.0  # 302 + 2.0


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    # Test top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird.bounds() == (100, 0, 130, 20)
    
    # Test bottom boundary
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird.bounds() == (100, 580, 130, 600)


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe left by 3 units
    pipe.move(-3)
    assert pipe.x == 197
    
    # Move pipe right by 5 units
    pipe.move(5)
    assert pipe.x == 202


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect == (200, 0, 250, 175)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect == (200, 325, 250, 600)


def test_collision_detection():
    """Test collision detection between Bird and Pipe."""
    from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe
    
    # Create a bird and pipe
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Test bird hits top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True
    
    # Test bird hits bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True
    
    # Test bird hits pipe
    bird.y = 200  # Position where it would hit upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test bird misses pipe
    bird.y = 300  # Position where it would pass through gap
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_step_with_gravity():
    """Test Game step function with gravity applied."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state['bird']['y'] == 300  # Default bird y position
    assert state['bird']['vy'] == 0   # Default velocity
    
    # Step once
    game.step()
    state = game.get_state()
    
    # Velocity should increase due to gravity
    assert state['bird']['vy'] == 0.5
    
    # Y position should increase
    assert state['bird']['y'] == 300.5


def test_game_flap():
    """Test Game flap function."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state['bird']['vy'] == 0
    
    # Flap
    game.flap()
    state = game.get_state()
    
    # Velocity should be negative (upward)
    assert state['bird']['vy'] == -8.0


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_scoring():
    """Test Game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe (but not through it)
    game.bird.x = 240  # Past the pipe's right edge
    
    # Step to trigger scoring check
    game.step()
    
    # Should have scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test Game collision detection during step."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 200  # Position where it would hit upper pipe
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.bird.x = 240
    game.step()
    
    # Verify initial conditions
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Check that everything is reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test Game completion when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe off screen
    game.pipes[0].x = -100
    
    # Step until pipe is removed
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'