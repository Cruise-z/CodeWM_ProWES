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
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply negative velocity
    bird.flap()
    assert bird.vy < 0
    
    # Second flap should apply another impulse
    bird.flap()
    assert bird.vy < 0


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    g = 0.5
    bird.apply_gravity(g)
    assert bird.vy == g
    
    bird.apply_gravity(g)
    assert bird.vy == 2 * g


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Start with known velocity
    bird.vy = 5.0
    initial_y = bird.y
    
    # Update position
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset to initial state."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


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
    
    dx = 3.0
    initial_x = pipe.x
    
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body rectangles calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rectangle (from top to gap_top)
    expected_upper = (300, 0, 360, 175)  # x, y, x+w, y+h
    assert upper_rect == expected_upper
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    expected_lower = (300, 425, 360, 600)
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 25, 25)
    assert not rects_intersect(a, b)
    
    # Intersecting rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 15, 15)
    assert rects_intersect(a, b)
    
    # Touching edges
    a = (0, 0, 10, 10)
    b = (10, 0, 20, 10)
    assert not rects_intersect(a, b)


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird inside boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert not bird_hits_boundary(bird, 600)
    
    # Bird hits bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600)
    
    # Bird hits top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600)


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=60, gap_y=250, gap_size=150)
    
    # Bird should collide with pipe body (since it's overlapping)
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Move bird outside of pipe horizontally
    bird = Bird(x=200, y=300, width=30, height=20)
    assert not bird_hits_pipe(bird, pipe, 600)
    
    # Move bird into gap area vertically
    bird = Bird(x=100, y=200, width=30, height=20)
    assert not bird_hits_pipe(bird, pipe, 600)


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
    assert pipe in game.pipes
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Take a step
    game.step()
    
    # Check that pipe moved
    assert game.pipes[0].x < 300


def test_game_flap():
    """Test game flap functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Flap should apply impulse to bird
    vy_before = game.bird.vy
    game.flap()
    assert game.bird.vy < vy_before


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 360  # Past pipe's right edge
    game.bird.y = 250  # In gap
    
    # Take steps until collision check
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Check score incremented
    assert game.score == 1


def test_game_collision_detection():
    """Test collision detection during gameplay."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 300
    game.bird.y = 250
    
    # Take steps until collision check
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Check game over state
    assert game.state == 'game_over'


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add pipes and make some moves
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 200
    game.bird.y = 300
    game.score = 10
    
    # Take a step
    game.step()
    
    # Reset game
    game.reset()
    
    # Check reset conditions
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test getting current game state."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert len(state['pipes']) == 1