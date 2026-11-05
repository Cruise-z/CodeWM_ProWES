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
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_gravity():
    """Test gravity application and vertical movement."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity multiple times
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == gravity
    
    bird.apply_gravity(gravity)
    assert bird.vy == 2 * gravity
    
    # Update position with current velocity
    initial_y = bird.y
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_flap():
    """Test flap impulse application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Store initial velocity
    initial_vy = bird.vy
    
    # Flap should apply negative impulse (upward force)
    bird.flap()
    assert bird.vy < initial_vy


def test_bird_boundaries():
    """Test boundary collision detection."""
    # Top boundary collision
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bottom boundary collision
    bird = Bird(x=100.0, y=600.0, width=30, height=30)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    assert bird_hits_boundary(bird, world_height=600) is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Move pipe left
    dx = 3.0
    pipe.move(-dx)
    assert pipe.x == 300.0 - dx


def test_pipe_gap_bounds():
    """Test gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test pipe body rectangles for collision detection."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # World height is 600
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rectangle
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 175.0  # bottom (gap_y - gap_size/2)
    
    # Lower pipe rectangle
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 425.0  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_rectangles_intersect():
    """Test rectangle intersection logic."""
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Non-intersecting rectangles
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Touching edges
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is False  # Edges don't count as intersect


def test_collision_detection():
    """Test full bird-pipe collision detection."""
    # Create bird and pipe
    bird = Bird(x=320.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should collide with lower pipe
    assert bird_hits_pipe(bird, pipe, world_height=600) is True
    
    # Move bird outside of pipe
    bird = Bird(x=400.0, y=300.0, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, world_height=600) is False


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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic stepping functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Step forward
    game.step()
    
    # Check that pipe moved
    assert game.pipes[0].x == 300 - 3.0


def test_game_flap():
    """Test bird flapping action."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Initially bird should be at rest
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should be negative (upward)
    assert game.bird.vy < 0.0


def test_game_scoring():
    """Test scoring when bird passes through pipes."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird such that it would pass the pipe
    game.bird.x = 360  # Just past the pipe's right edge
    game.bird.y = 250  # In the middle of the gap
    
    # Step to trigger scoring logic
    game.step()
    
    # The pipe should be marked as scored
    assert pipe.scored is True
    assert game.score == 1


def test_game_collision_detection():
    """Test game detects collisions correctly."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird such that it collides with pipe
    game.bird.x = 320
    game.bird.y = 300  # This should hit the lower pipe
    
    # Step to trigger collision detection
    game.step()
    
    # Game should detect collision and set state
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test resetting the game state."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add some pipes
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    
    # Add some score
    game.score = 5
    
    # Perform a step to get non-default bird position
    game.step()
    
    # Store initial state
    original_bird_pos = (game.bird.x, game.bird.y)
    
    # Reset game
    game.reset()
    
    # Check reset values
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0  # Default position
    assert game.bird.y == 300.0  # Default position
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.vy == 0.0


def test_game_completion():
    """Test game completion when no pipes remain and flag is set."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Configure to end when no pipes
    game.end_when_no_pipes = True
    
    # Add a pipe and then move it off-screen
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move the pipe off-screen
    pipe.x = -100
    
    # Step to trigger cleanup
    game.step()
    
    # Pipe should be removed
    assert len(game.pipes) == 0
    
    # Since end_when_no_pipes is True, game should be completed
    assert game.state == 'completed'


def test_get_state():
    """Test state retrieval."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['bird']['x'] == 100.0
    assert state['bird']['y'] == 300.0
    assert state['bird']['vy'] == 0.0
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 300.0
    assert state['pipes'][0]['gap_y'] == 250.0