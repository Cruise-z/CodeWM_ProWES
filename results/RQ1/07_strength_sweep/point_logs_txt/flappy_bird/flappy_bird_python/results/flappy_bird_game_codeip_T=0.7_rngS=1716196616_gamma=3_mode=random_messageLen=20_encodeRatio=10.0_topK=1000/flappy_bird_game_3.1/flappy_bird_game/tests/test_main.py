"""
Automated tests for the Flappy Bird game implementation.
Tests cover core game mechanics including bird physics, pipe management,
collision detection, scoring, and game state transitions.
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
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    # Initial state
    assert bird.vy == 0
    assert bird.alive is True
    
    # Apply flap
    bird.flap()
    
    # Check velocity changed
    assert bird.vy == -8.0
    assert bird.alive is True


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.5


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    # Initial position
    assert bird.x == 100
    assert bird.y == 300
    
    # Update with velocity
    bird.vy = 5.0
    bird.update_position()
    
    assert bird.y == 305.0


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_boundary_collision_top():
    """Test Bird collision with top boundary."""
    bird = Bird(x=100, y=0, width=30, height=30, flap_impulse=-8.0)
    
    # At top boundary
    assert bird_hits_boundary(bird, 600) is True
    
    # Just above boundary
    bird.y = 1
    assert bird_hits_boundary(bird, 600) is False


def test_bird_boundary_collision_bottom():
    """Test Bird collision with bottom boundary."""
    bird = Bird(x=100, y=600, width=30, height=30, flap_impulse=-8.0)
    
    # At bottom boundary
    assert bird_hits_boundary(bird, 600) is True
    
    # Just below boundary
    bird.y = 599
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    
    assert pipe.x == 297


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2  # 125
    assert gap_bottom == 200 + 150 / 2  # 275


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 125  # bottom
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 275  # top
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching edges
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False
    
    # One inside another
    rect_a = (0, 0, 20, 20)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True


def test_bird_pipe_collision_upper():
    """Test Bird collision with upper pipe."""
    bird = Bird(x=320, y=100, width=30, height=30, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird in upper pipe area
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_pipe_collision_lower():
    """Test Bird collision with lower pipe."""
    bird = Bird(x=320, y=300, width=30, height=30, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird in lower pipe area
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_pipe_no_collision():
    """Test Bird not colliding with pipe when in gap."""
    bird = Bird(x=320, y=200, width=30, height=30, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird in gap area
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.state == 'running'
    
    # Step once
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.vy == 0.5
    assert game.bird.y == 300.5
    assert game.state == 'running'


def test_game_step_with_pipe():
    """Test game stepping with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    assert len(game.pipes) == 1
    assert game.pipes[0].x == 300
    assert game.state == 'running'
    
    # Step once
    game.step()
    
    # Pipe should move left
    assert game.pipes[0].x == 297
    assert game.state == 'running'


def test_game_flap():
    """Test bird flap functionality through game interface."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0


def test_game_collision_detection():
    """Test game collision detection with boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 600
    game.bird.vy = 0
    
    # Step should detect collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass pipe
    game.bird.x = 360  # Past the right side of pipe
    game.bird.y = 200  # In the gap
    
    # Step until pipe is scored
    while not pipe.scored:
        game.step()
    
    # Score should increment
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and advance game
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.y = 500
    game.flap()
    game.step()
    
    # Verify game has changed
    assert game.state == 'game_over'
    assert game.score == 0
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Game should return to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    state = game.get_state()
    
    assert state['world_width'] == 400
    assert state['world_height'] == 600
    assert state['gravity'] == 0.5
    assert state['pipe_speed'] == 3.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    
    # Bird data
    bird_state = state['bird']
    assert bird_state['x'] == 100
    assert bird_state['y'] == 300
    assert bird_state['vy'] == 0
    assert bird_state['alive'] is True
    assert bird_state['collided'] is False
    
    # Pipe data
    pipe_state = state['pipes'][0]
    assert pipe_state['x'] == 300
    assert pipe_state['width'] == 60
    assert pipe_state['gap_y'] == 200
    assert pipe_state['gap_size'] == 150
    assert pipe_state['active'] is True
    assert pipe_state['scored'] is False