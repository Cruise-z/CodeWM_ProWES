"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics, 
collision detection, scoring, and state management.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization():
    """Test Bird object initialization with default values."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0


def test_bird_flap():
    """Test Bird flap impulse application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial velocity should be zero
    assert bird.vy == 0.0
    
    # Apply flap
    bird.flap()
    
    # Velocity should be set to flap_impulse
    assert bird.vy == -8.0


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Change bird state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset bird
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Test with a world height of 600
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 175.0  # bottom (gap_top)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 325.0  # top (gap_bottom)
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Rectangles intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # One rectangle inside another
    rect_a = (0, 0, 20, 20)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Bird hits bottom boundary
    bird.y = 600.0  # world height is 600
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hits top boundary
    bird.y = -1.0
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird doesn't hit boundaries
    bird.y = 300.0
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe
    bird.x = 300.0
    bird.y = 170.0  # Just above gap
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird.y = 330.0  # Just below gap
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird doesn't collide with gap
    bird.y = 250.0  # In gap
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird outside pipe horizontally
    bird.x = 400.0
    bird.y = 300.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game object initialization."""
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
    assert game.bird is not None
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    
    # Take a step
    game.step()
    
    # Check bird position changed due to gravity
    assert game.bird.y > 300.0  # Should have fallen
    assert game.bird.vy > 0.0   # Should be falling
    
    # Check pipe moved
    assert game.pipes[0].x < 300.0  # Should have moved left


def test_game_flap():
    """Test bird flap functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should be set to flap_impulse
    assert game.bird.vy == -8.0


def test_game_boundary_collision():
    """Test game detects boundary collisions."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600.0
    
    # Take a step - should detect collision
    game.step()
    
    # Check game state changed to game_over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_pipe_collision():
    """Test game detects pipe collisions."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 300.0
    game.bird.y = 200.0  # Will hit upper pipe
    
    # Take a step
    game.step()
    
    # Check game state changed to game_over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass pipe (after pipe's right edge)
    game.bird.x = 360.0  # Past pipe's right edge
    game.bird.y = 250.0  # In gap
    
    # Take a step
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 360.0  # Past pipe's right edge
    game.bird.y = 250.0
    game.step()  # This scores
    assert game.score == 1
    
    # Game over
    game.bird.y = 600.0  # Hit bottom
    game.step()
    assert game.state == 'game_over'
    
    # Reset game
    game.reset()
    
    # Check all initial conditions restored
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes=True."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True  # Enable completion condition
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move pipe off screen
    pipe.x = -100
    
    # Take a step
    game.step()
    
    # Check game state changed to completed
    assert game.state == 'completed'