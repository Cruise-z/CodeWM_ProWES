"""
Tests for the Flappy Bird game implementation.
These tests cover the deterministic, step-based API of the game.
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
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap behavior."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    bird.vy = 5.0
    bird.alive = False
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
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
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    # Upper pipe region (from top to gap_top)
    expected_upper = (300, 0, 360, 175)
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300, 425, 360, 600)
    assert upper_rect == expected_upper
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching edges (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, world_height=600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=320, y=150, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=450, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True
    
    # Bird does not collide with pipe
    bird = Bird(x=320, y=300, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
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
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Step the game
    game.step()
    
    # Bird should have fallen due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    
    # Pipe should have moved
    assert game.pipes[0].x < 300


def test_game_flap():
    """Test bird flap action."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_collision_with_boundary():
    """Test game ends when bird hits boundary."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    # Force bird to hit bottom boundary
    game.bird.y = 600
    game.bird.vy = 0
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game ends when bird hits a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    # Add a pipe that bird will hit
    pipe = game.add_pipe(x=150, width=60, gap_y=300, gap_size=150)
    # Position bird to hit pipe
    game.bird.x = 150
    game.bird.y = 250
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    # Add a pipe
    pipe = game.add_pipe(x=150, width=60, gap_y=300, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 170  # Past the pipe's right edge
    game.bird.y = 300  # Within pipe gap
    
    # Step to trigger scoring
    game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    # Add a pipe and score
    pipe = game.add_pipe(x=150, width=60, gap_y=300, gap_size=150)
    game.bird.x = 170
    game.bird.y = 300
    game.step()
    
    # Verify game has state
    assert game.score == 1
    assert game.state == 'running'
    
    # Reset the game
    game.reset()
    
    # Verify reset conditions
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion_when_no_pipes():
    """Test game completion when end_when_no_pipes is True and no active pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.end_when_no_pipes = True
    
    # Step until all pipes are off screen
    for _ in range(20):  # Enough steps to clear any pipes
        game.step()
    
    assert game.state == 'completed'


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    state = game.get_state()
    expected_keys = {'bird', 'pipes', 'score', 'game_over', 'completed'}
    assert set(state.keys()) >= expected_keys
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    assert 'alive' in state['bird']
    assert 'collided' in state['bird']