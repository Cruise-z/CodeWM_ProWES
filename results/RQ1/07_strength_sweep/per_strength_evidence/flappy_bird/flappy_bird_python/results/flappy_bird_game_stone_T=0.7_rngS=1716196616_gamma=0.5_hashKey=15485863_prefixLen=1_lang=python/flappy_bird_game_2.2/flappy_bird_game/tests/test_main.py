"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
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
    bird = Bird(x=100, y=300, width=34, height=24)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 34
    assert bird.height == 24
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird apply_gravity method."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird update_position method."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_y = bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=34, height=24)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 134
    assert bottom == 324


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=34, height=24)
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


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
    """Test Pipe move method."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap_bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body_regions calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 125  # bottom (200 - 75)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (200 + 75)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird hits boundary collision detection."""
    # Bird within bounds
    bird = Bird(x=100, y=300, width=34, height=24)
    assert bird_hits_boundary(bird, world_height=600) is False
    
    # Bird hitting bottom
    bird = Bird(x=100, y=600, width=34, height=24)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird hitting top
    bird = Bird(x=100, y=0, width=34, height=24)
    assert bird_hits_boundary(bird, world_height=600) is True


def test_collision_bird_hits_pipe_upper():
    """Test bird hits upper pipe collision."""
    bird = Bird(x=320, y=100, width=34, height=24)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird hits lower pipe collision."""
    bird = Bird(x=320, y=400, width=34, height=24)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True


def test_collision_bird_misses_pipe():
    """Test bird misses pipe entirely."""
    bird = Bird(x=320, y=250, width=34, height=24)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is False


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
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test Game step method without collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['score'] == 0
    assert state['state'] == 'running'
    
    # Step the game
    game.step()
    
    # After step, bird should fall due to gravity
    state = game.get_state()
    assert state['bird']['y'] > 300  # Bird should have fallen
    assert state['bird']['vy'] > 0   # Velocity should be positive (falling)
    assert state['score'] == 0       # Score should not change
    assert state['state'] == 'running'


def test_game_flap():
    """Test Game flap method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state['bird']['vy'] == 0
    
    # Flap
    game.flap()
    
    # After flap, bird should have upward velocity
    state = game.get_state()
    assert state['bird']['vy'] < 0


def test_game_bird_collision_with_boundary():
    """Test Game detects bird collision with boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to bottom boundary
    game.bird.y = 600
    game.bird.vy = 0
    
    # Step the game
    game.step()
    
    # Should be game over due to boundary collision
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_bird_collision_with_pipe():
    """Test Game detects bird collision with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 320
    game.bird.y = 100
    
    # Step the game
    game.step()
    
    # Should be game over due to pipe collision
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test Game scoring when bird passes pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 350  # Past the pipe
    game.bird.y = 200  # Within the gap
    
    # Step the game multiple times to ensure pipe is processed
    for _ in range(10):
        game.step()
    
    # Score should increment
    state = game.get_state()
    assert state['score'] == 1


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.y = 500
    game.bird.vy = 10
    game.score = 5
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_completion():
    """Test Game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 350
    game.bird.y = 200
    
    # Move the pipe off screen
    game.pipes[0].x = -100
    
    # Step until pipe is removed and no pipes remain
    for _ in range(20):
        game.step()
        if not game.pipes:
            break
    
    # Game should be completed
    state = game.get_state()
    assert state['state'] == 'completed'


def test_game_get_state():
    """Test Game get_state returns correct data structure."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    state = game.get_state()
    
    # Check structure
    assert 'bird' in state
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check values
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert len(state['pipes']) == 1
    assert state['score'] == 0
    assert state['state'] == 'running'