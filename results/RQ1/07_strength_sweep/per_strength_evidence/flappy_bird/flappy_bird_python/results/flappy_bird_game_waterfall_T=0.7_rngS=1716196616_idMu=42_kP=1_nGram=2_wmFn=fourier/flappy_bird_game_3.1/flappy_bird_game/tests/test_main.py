"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

import pytest
from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe, rects_intersect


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
    """Test Bird flap behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_velocity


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
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe rect: (x, 0, width, gap_y)
    assert upper_rect == (300, 0, 50, 200)
    # Lower pipe rect: (x, gap_y + gap_size, width, world_height - (gap_y + gap_size))
    assert lower_rect == (300, 350, 50, 250)


def test_collision_bird_boundary():
    """Test bird boundary collision detection."""
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hits bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hits top boundary
    bird.y = 0
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_pipe():
    """Test bird vs pipe collision detection."""
    # Bird not colliding with pipe
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=150, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird colliding with upper pipe
    bird.x = 160
    bird.y = 150
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird colliding with lower pipe
    bird.y = 350
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passing through pipe gap (no collision)
    bird.y = 275
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_collision_rects_intersect():
    """Test rectangle intersection detection."""
    # Rectangles intersecting
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles not intersecting
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 10, 10)
    assert rects_intersect(rect1, rect2) is False
    
    # One rectangle inside another
    rect1 = (0, 0, 20, 20)
    rect2 = (5, 5, 10, 10)
    assert rects_intersect(rect1, rect2) is True


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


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


def test_game_step_basic_movement():
    """Test basic game step with gravity and movement."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    
    # Step the game forward
    game.step()
    
    # Bird should fall due to gravity
    expected_velocity = initial_bird_vy + game.gravity
    expected_y = initial_bird_y + expected_velocity
    assert game.bird.vy == expected_velocity
    assert game.bird.y == expected_y


def test_game_step_with_pipe():
    """Test game step with an added pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    initial_pipe_x = game.pipes[0].x
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    
    # Step the game forward
    game.step()
    
    # Pipe should move left
    assert game.pipes[0].x == initial_pipe_x - game.pipe_speed
    
    # Bird should fall due to gravity
    expected_velocity = initial_bird_y + game.gravity
    assert game.bird.y == expected_velocity


def test_game_flap():
    """Test flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_velocity = game.bird.vy
    
    # Flap the bird
    game.flap()
    
    # Bird's velocity should decrease (upward motion)
    expected_velocity = initial_velocity - game.bird.flap_impulse
    assert game.bird.vy == expected_velocity


def test_game_collision_detection():
    """Test collision detection with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Make bird hit bottom boundary
    game.bird.y = 600
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over due to boundary collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 130
    game.bird.y = 250
    
    # Step to trigger scoring check
    game.step()
    
    # Score should increase
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.y = 600
    
    # Trigger game over
    game.step()
    
    # Reset game
    game.reset()
    
    # Game state should be reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test getting game state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    state = game.get_state()
    
    # Check that state contains required keys
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check bird data
    bird_data = state['bird']
    assert bird_data['x'] == game.bird.x
    assert bird_data['y'] == game.bird.y
    assert bird_data['vy'] == game.bird.vy
    assert bird_data['alive'] == game.bird.alive
    
    # Check pipe data
    assert len(state['pipes']) == 1
    pipe_data = state['pipes'][0]
    assert pipe_data['x'] == game.pipes[0].x
    assert pipe_data['width'] == game.pipes[0].width
    assert pipe_data['gap_y'] == game.pipes[0].gap_y
    assert pipe_data['gap_size'] == game.pipes[0].gap_size
    assert pipe_data['active'] == game.pipes[0].active
    assert pipe_data['scored'] == game.pipes[0].scored
    
    # Check other state
    assert state['score'] == game.score
    assert state['state'] == game.state