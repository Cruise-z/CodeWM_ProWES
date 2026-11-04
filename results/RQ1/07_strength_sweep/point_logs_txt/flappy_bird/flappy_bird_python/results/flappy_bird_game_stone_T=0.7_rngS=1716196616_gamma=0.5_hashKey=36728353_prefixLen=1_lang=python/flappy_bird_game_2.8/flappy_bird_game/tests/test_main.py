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
    
    # Velocity should change due to flap impulse
    assert bird.vy != initial_velocity
    assert bird.vy < 0  # Should be upward


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    
    # Velocity should increase (become more negative)
    assert bird.vy > initial_velocity
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    bird.update_position()
    
    # Position should change based on velocity
    assert bird.x == initial_x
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
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175.0
    assert gap_bottom == 250 + 150 / 2  # 325.0


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect: (x, 0, width, gap_y - gap_size/2)
    expected_upper = (300.0, 0, 60, 175.0)
    # Lower pipe rect: (x, gap_y + gap_size/2, width, world_height)
    expected_lower = (300.0, 325.0, 60, 600)
    
    assert upper_rect == expected_upper
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 10, 10)
    assert rects_intersect(a, b) is False
    
    # Intersecting rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 10, 10)
    assert rects_intersect(a, b) is True
    
    # Edge touching rectangles
    a = (0, 0, 10, 10)
    b = (10, 0, 10, 10)
    assert rects_intersect(a, b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    world_height = 600
    
    # Inside boundaries - should not collide
    assert bird_hits_boundary(bird, world_height) is False
    
    # Top boundary collision
    bird.y = 0
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bottom boundary collision
    bird.y = world_height - bird.height
    assert bird_hits_boundary(bird, world_height) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    # Bird should not collide with pipe at this position
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    # Place bird in pipe gap - should not collide
    bird.y = 250.0  # Center of gap
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    # Place bird above gap - should collide with upper pipe
    bird.y = 100.0
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Place bird below gap - should collide with lower pipe
    bird.y = 400.0
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_game_initialization():
    """Test Game initialization and properties."""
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
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping without pipes."""
    game = Game(400, 600, 0.5, 3.0)
    
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    
    game.step()
    
    # State should remain running
    current_state = game.get_state()
    assert current_state['state'] == 'running'
    assert current_state['score'] == 0


def test_game_flap():
    """Test flap functionality in game."""
    game = Game(400, 600, 0.5, 3.0)
    
    initial_velocity = game.bird.vy
    game.flap()
    
    # Bird velocity should change
    assert game.bird.vy != initial_velocity


def test_game_step_with_bird_gravity():
    """Test gravity application during step."""
    game = Game(400, 600, 0.5, 3.0)
    
    initial_velocity = game.bird.vy
    game.step()
    
    # Velocity should have increased due to gravity
    assert game.bird.vy > initial_velocity


def test_game_step_with_pipe_movement():
    """Test pipe horizontal movement during step."""
    game = Game(400, 600, 0.5, 3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    initial_x = pipe.x
    game.step()
    
    # Pipe should have moved left
    assert pipe.x == initial_x - game.pipe_speed


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(400, 600, 0.5, 3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 360  # Past the right side of the pipe
    game.bird.y = 300  # In the middle of the gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection logic."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 300
    game.bird.y = 250  # Above the gap
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 360
    game.step()
    
    # Verify initial state
    assert game.score == 1
    assert len(game.pipes) == 1
    assert game.state == 'running'
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    pipe.x = -pipe.width  # Move pipe completely off screen
    pipe.active = False  # Mark as inactive
    
    # Step to trigger completion check
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'