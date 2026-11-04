"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game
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
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_velocity + 0.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    bird.update_position()
    
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and basic properties."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200.0
    assert gap_bottom == 350.0


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 350.0  # right
    assert upper_rect[3] == 200.0  # bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 350.0  # top
    assert lower_rect[2] == 350.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Touching edges
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Inside boundaries - should not collide
    assert bird_hits_boundary(bird, 600) is False
    
    # Hit top boundary
    bird.y = 0.0
    assert bird_hits_boundary(bird, 600) is True
    
    # Hit bottom boundary
    bird.y = 580.0  # 600 - 20 (bird height)
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=50, gap_y=200, gap_size=150)
    
    # Bird above pipe gap - should not collide
    bird.y = 150.0
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird below pipe gap - should not collide
    bird.y = 370.0
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird within pipe gap - should collide
    bird.y = 250.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird touching upper pipe - should collide
    bird.y = 200.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird touching lower pipe - should collide
    bird.y = 350.0
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game initialization and basic properties."""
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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_flap():
    """Test flap functionality in game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    initial_velocity = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_step_no_pipes():
    """Test stepping with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_score = game.score
    initial_state = game.state
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    
    game.step()
    
    # Should advance time and apply gravity
    assert game.bird.y == initial_bird_y + initial_bird_vy + game.gravity
    assert game.bird.vy == initial_bird_vy + game.gravity
    assert game.score == initial_score
    assert game.state == initial_state


def test_game_step_with_pipe_collision():
    """Test stepping with pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 120.0
    game.bird.y = 250.0  # Within pipe gap
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test stepping with boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Position bird at top boundary
    game.bird.y = 0.0
    game.bird.vy = 0.0
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring logic."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 140.0  # After pipe edge
    game.bird.y = 300.0  # Within pipe gap
    
    game.step()
    
    assert game.score == 1
    assert game.pipes[0].scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 200.0
    game.bird.y = 300.0
    game.score = 5
    game.state = 'game_over'
    
    game.reset()
    
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_get_state():
    """Test getting game state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    state = game.get_state()
    
    expected_keys = {
        'bird_x', 'bird_y', 'bird_vy', 
        'score', 'state', 'pipes'
    }
    
    assert set(state.keys()) >= expected_keys
    assert state['bird_x'] == 100.0
    assert state['bird_y'] == 300.0
    assert state['bird_vy'] == 0.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 100
    assert state['pipes'][0]['width'] == 50
    assert state['pipes'][0]['gap_y'] == 200
    assert state['pipes'][0]['gap_size'] == 150