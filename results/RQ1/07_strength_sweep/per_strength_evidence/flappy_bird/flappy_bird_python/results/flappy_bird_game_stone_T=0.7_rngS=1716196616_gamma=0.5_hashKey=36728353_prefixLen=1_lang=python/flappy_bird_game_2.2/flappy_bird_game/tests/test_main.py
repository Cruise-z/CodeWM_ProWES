"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game
using pytest.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe, rects_intersect


def test_bird_initialization():
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird apply_gravity method."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird update_position method."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test Bird reset method."""
    bird = Bird(x=100, y=300, width=30, height=30)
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
    """Test Pipe initialization with default values."""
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
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test Pipe gap_bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body_regions calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 200  # bottom
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 25, 25)
    assert rects_intersect(a, b) is False
    
    # Intersecting rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 15, 15)
    assert rects_intersect(a, b) is True
    
    # Touching edges
    a = (0, 0, 10, 10)
    b = (10, 0, 20, 10)
    assert rects_intersect(a, b) is False  # Not intersecting, just touching


def test_collision_bird_hits_boundary():
    """Test bird hits boundary collision detection."""
    bird = Bird(x=100, y=300, width=30, height=30)
    world_height = 600
    
    # Within boundaries
    assert bird_hits_boundary(bird, world_height) is False
    
    # Hit top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, world_height) is True
    
    # Hit bottom boundary
    bird.y = world_height
    assert bird_hits_boundary(bird, world_height) is True


def test_collision_bird_hits_pipe():
    """Test bird hits pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=30)
    pipe = Pipe(x=90, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    # Bird within gap - no collision
    bird.y = 250
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    # Bird hits upper pipe
    bird.y = 190
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird hits lower pipe
    bird.y = 360
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_game_initialization():
    """Test Game initialization with default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test Game step method without any pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert game.bird.alive is True
    
    # Step the game
    game.step()
    
    # State should remain running
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert game.bird.alive is True


def test_game_step_with_pipe_collision():
    """Test Game step method with pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 100
    game.bird.y = 250  # Inside gap initially, but let's move it to hit pipe
    
    # Move bird into collision position
    game.bird.y = 190  # Hit upper pipe
    
    # Step the game
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test Game step method with scoring."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 150  # After the pipe's x position
    game.bird.y = 300  # Within gap
    
    # Step the game
    game.step()
    
    # Should have scored
    state = game.get_state()
    assert state['score'] == 1
    assert pipe.scored is True


def test_game_flap():
    """Test Game flap method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_reset():
    """Test Game reset method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    game.bird.x = 150
    game.bird.y = 300
    game.step()  # This should score
    
    # Verify we have scored
    assert game.score == 1
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird x position
    assert game.bird.y == 300  # Default bird y position


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    state = game.get_state()
    assert 'score' in state
    assert 'state' in state
    assert 'bird' in state
    assert 'pipes' in state
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['pipes'] == []