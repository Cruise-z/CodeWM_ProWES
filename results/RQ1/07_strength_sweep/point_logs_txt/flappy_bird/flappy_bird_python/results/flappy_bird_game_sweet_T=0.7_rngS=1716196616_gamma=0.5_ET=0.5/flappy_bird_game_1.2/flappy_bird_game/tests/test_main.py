"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
using pytest.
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
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # 300 + 5


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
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
    """Test Pipe initialization."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 197.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 125  # gap_y - gap_size/2 = 250 - 75
    assert gap_bottom == 375  # gap_y + gap_size/2 = 250 + 75


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # World height is 600
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe: from top to gap_top
    assert upper_rect[0] == 200  # x
    assert upper_rect[1] == 0   # y (top of screen)
    assert upper_rect[2] == 50  # width
    assert upper_rect[3] == 125  # height (gap_top)
    
    # Lower pipe: from gap_bottom to bottom
    assert lower_rect[0] == 200  # x
    assert lower_rect[1] == 375  # y (gap_bottom)
    assert lower_rect[2] == 50   # width
    assert lower_rect[3] == 225  # height (600 - gap_bottom)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hitting top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting bottom boundary
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Pipe that doesn't collide with bird
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird collides with upper pipe
    bird = Bird(x=220, y=100, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=220, y=400, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game initialization."""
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
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.state == 'running'


def test_game_step_with_collision():
    """Test game step when bird collides with boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 590
    
    # Step the game
    game.step()
    
    # Should detect collision and change state
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_pipe_collision():
    """Test game step when bird collides with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    pipe = game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 160
    game.bird.y = 250
    
    # Step the game
    game.step()
    
    # Should detect collision and change state
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Velocity should have changed
    assert game.bird.vy == -8.0


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 160
    game.bird.y = 250
    
    # Step until bird passes pipe
    for _ in range(20):
        game.step()
        if game.bird.x < pipe.x - pipe.width:
            break
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    game.bird.x = 160
    game.bird.y = 250
    
    # Step to score
    for _ in range(20):
        game.step()
        if game.bird.x < pipe.x - pipe.width:
            break
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # State should be back to initial
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    expected_keys = {'bird_x', 'bird_y', 'bird_velocity', 'pipes', 'score', 'game_over', 'completed'}
    assert set(state.keys()) >= expected_keys
    
    assert state['bird_x'] == 100
    assert state['bird_y'] == 300
    assert state['bird_velocity'] == 0
    assert state['pipes'] == []
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Disable automatic pipe removal
    game.end_when_no_pipes = True
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Move pipe off-screen
    pipe.x = -100
    
    # Step until pipes are removed
    for _ in range(20):
        game.step()
        if len(game.pipes) == 0:
            break
    
    # Game should be completed
    assert game.state == 'completed'