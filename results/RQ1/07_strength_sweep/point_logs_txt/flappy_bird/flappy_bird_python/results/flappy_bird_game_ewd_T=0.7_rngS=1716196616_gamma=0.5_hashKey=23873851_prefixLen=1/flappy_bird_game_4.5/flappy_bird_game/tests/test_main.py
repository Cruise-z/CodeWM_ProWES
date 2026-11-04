"""
Test suite for the Flappy Bird game implementation.
Tests cover core game logic, deterministic behavior, and proper state transitions.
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
    bird = Bird(x=100, y=300, width=30, height=30)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Initial state
    assert bird.x == 100
    assert bird.y == 300
    
    # Update with velocity
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == 305.0


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move left by 3 units
    pipe.move(-3)
    assert pipe.x == 297


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 175  # bottom (gap_top)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 325  # top (gap_bottom)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Overlapping rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Non-overlapping rectangles
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Touching rectangles (edge cases)
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is False  # Not considered intersecting


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Within boundaries - should not collide
    assert bird_hits_boundary(bird, 600) is False
    
    # Top boundary collision
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary collision
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Bird outside pipe area - no collision
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird colliding with upper pipe
    bird.x = 320
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird colliding with lower pipe
    bird.y = 400
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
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
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.score == 0
    assert game.state == 'running'
    
    # Take a step
    game.step()
    
    # Gravity applied, position updated
    assert game.bird.vy == 0.5
    assert game.bird.y == 300.5
    
    # Pipe moved
    assert game.pipes[0].x == 297  # 300 - 3


def test_game_step_flap():
    """Test game step with flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Flap
    game.flap()
    
    # Take a step
    game.step()
    
    # Should have positive velocity from flap
    assert game.bird.vy == -8.0 + 0.5  # flap_impulse + gravity


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 360  # Beyond the pipe's right edge
    game.bird.y = 300
    
    # Take steps until pipe is scored
    for _ in range(5):  # enough steps to trigger scoring
        game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game detects collisions correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 320
    game.bird.y = 200  # This should hit upper pipe
    
    # Take steps to trigger collision detection
    for _ in range(20):
        game.step()
        if game.state == 'game_over':
            break
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Modify state
    game.bird.x = 200
    game.bird.y = 200
    game.bird.vy = 5.0
    game.score = 10
    
    # Take a step and cause collision
    game.bird.x = 320
    game.bird.y = 200
    for _ in range(20):
        game.step()
        if game.state == 'game_over':
            break
    
    # Reset game
    game.reset()
    
    # Check all initial conditions restored
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test get_state method returns correct information."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    expected_keys = {'score', 'game_over', 'completed', 'bird', 'pipes'}
    assert set(state.keys()) >= expected_keys
    
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 300
    assert state['pipes'][0]['gap_y'] == 250