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
    
    # Flap should increase velocity
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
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
    
    # Reset bird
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
    
    # Move pipe
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 125  # bottom (gap_y - gap_size/2)
    
    # Lower pipe rect
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection detection."""
    # Rectangles that intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles that don't intersect
    rect3 = (0, 0, 5, 5)
    rect4 = (6, 6, 10, 10)
    assert rects_intersect(rect3, rect4) is False
    
    # Rectangles sharing edges don't intersect
    rect5 = (0, 0, 5, 5)
    rect6 = (5, 0, 10, 5)
    assert rects_intersect(rect5, rect6) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird inside bounds
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hits bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hits top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Bird inside pipe gap - no collision
    bird = Bird(x=320, y=200, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird hits upper pipe
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird hits lower pipe
    bird.y = 350
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game initialization."""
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
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic_movement():
    """Test basic game step with bird movement."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Initial state
    state = game.get_state()
    initial_y = state['bird']['y']
    initial_velocity = state['bird']['vy']
    
    # Step the game
    game.step()
    
    # Check position changed due to gravity and velocity
    new_state = game.get_state()
    new_y = new_state['bird']['y']
    new_velocity = new_state['bird']['vy']
    
    # Velocity should increase due to gravity
    assert new_velocity == initial_velocity + game.gravity
    # Y should change based on velocity
    assert new_y == initial_y + initial_velocity + game.gravity


def test_game_step_with_flap():
    """Test game step with bird flap."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Flap before stepping
    game.flap()
    
    # Get initial state
    state = game.get_state()
    initial_velocity = state['bird']['vy']
    
    # Step the game
    game.step()
    
    # Check that velocity decreased due to flap
    new_state = game.get_state()
    new_velocity = new_state['bird']['vy']
    
    assert new_velocity == initial_velocity - game.bird.flap_impulse + game.gravity


def test_game_step_collision_with_boundary():
    """Test game step with bird hitting bottom boundary."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600
    
    # Step to trigger collision
    game.step()
    
    # Check game over state
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_step_collision_with_pipe():
    """Test game step with bird colliding with pipe."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe that will collide
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 120
    game.bird.y = 250
    
    # Step to trigger collision
    game.step()
    
    # Check game over state
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test scoring mechanism when bird passes a pipe."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Position bird to pass pipe (but not score yet)
    game.bird.x = 120
    game.bird.y = 200
    
    # Step to get bird past the pipe's left edge
    game.step()
    
    # Bird should not be scored yet
    state = game.get_state()
    assert state['score'] == 0
    assert pipe.scored is False
    
    # Now move bird further past the pipe
    game.bird.x = 160
    game.step()
    
    # Bird should now be scored
    state = game.get_state()
    assert state['score'] == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    game.bird.x = 160
    game.step()  # Trigger scoring
    assert game.score == 1
    
    # Reset game
    game.reset()
    
    # Check everything is reset
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(400, 600, 0.5, 2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=-100, width=50, gap_y=300, gap_size=150)
    # Step multiple times to remove pipe from active list
    for _ in range(20):
        game.step()
    
    # Check that game completes
    state = game.get_state()
    assert state['state'] == 'completed'


def test_game_state_representation():
    """Test that game state can be correctly serialized."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    state = game.get_state()
    
    # Check required keys
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check bird data
    bird_data = state['bird']
    assert 'x' in bird_data
    assert 'y' in bird_data
    assert 'vy' in bird_data
    assert 'alive' in bird_data
    assert 'collided' in bird_data
    
    # Check pipe data
    assert isinstance(state['pipes'], list)
    if state['pipes']:
        pipe_data = state['pipes'][0]
        assert 'x' in pipe_data
        assert 'width' in pipe_data
        assert 'gap_y' in pipe_data
        assert 'gap_size' in pipe_data
        assert 'active' in pipe_data
        assert 'scored' in pipe_data