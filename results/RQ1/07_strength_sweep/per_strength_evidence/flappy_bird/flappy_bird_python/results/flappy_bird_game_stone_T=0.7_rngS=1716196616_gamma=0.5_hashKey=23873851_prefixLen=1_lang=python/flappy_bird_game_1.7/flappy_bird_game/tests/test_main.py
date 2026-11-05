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
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply positive impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200.0
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    # Move pipe left by 2 units
    pipe.move(-2.0)
    assert pipe.x == 198.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175.0
    assert gap_bottom == 250 + 150 / 2  # 325.0


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle (from top to gap_top)
    assert upper_rect[0] == 200.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 250.0  # right
    assert upper_rect[3] == 175.0  # bottom (gap_top)
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    assert lower_rect[0] == 200.0  # left
    assert lower_rect[1] == 325.0  # top (gap_bottom)
    assert lower_rect[2] == 250.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_rects_intersect():
    """Test rectangle intersection logic."""
    # Overlapping rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Non-overlapping rectangles
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Adjacent rectangles (touching but not overlapping)
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is False


def test_bird_hits_boundary():
    """Test boundary collision detection."""
    # Bird within bounds
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hitting bottom boundary
    bird = Bird(x=100.0, y=580.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True


def test_bird_hits_pipe_upper():
    """Test collision detection with upper pipe segment."""
    bird = Bird(x=210.0, y=170.0, width=30, height=20)
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_hits_pipe_lower():
    """Test collision detection with lower pipe segment."""
    bird = Bird(x=210.0, y=330.0, width=30, height=20)
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_passes_pipe():
    """Test bird passing through pipe without collision."""
    bird = Bird(x=260.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Take a step
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300.0
    assert game.bird.vy > 0.0
    assert game.pipes[0].x < 300.0  # Pipe should have moved left


def test_game_flap():
    """Test game flap functionality."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Initial state
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    assert game.bird.vy == -8.0


def test_game_collision_with_boundary():
    """Test game over when bird hits boundary."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Position bird at bottom boundary
    game.bird.y = 580.0
    
    # Take a step - should trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game over when bird hits a pipe."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 210.0
    game.bird.y = 170.0
    
    # Take a step - should trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes through a pipe."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 250.0  # Past the pipe's right edge
    game.bird.y = 300.0
    
    # Take a step - should score
    game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.bird.x = 250.0
    game.step()  # This scores
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Verify reset state
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.state == 'running'


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(400, 600, 0.5, 2.0)
    
    state = game.get_state()
    
    expected_keys = {'bird', 'pipes', 'score', 'state'}
    assert set(state.keys()) >= expected_keys
    
    assert state['score'] == 0
    assert state['state'] == 'running'
    
    # Check bird properties in state
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    assert 'alive' in state['bird']
    
    # Check pipes in state
    assert isinstance(state['pipes'], list)