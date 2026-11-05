"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game
without any GUI or real-time input dependencies.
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
    
    # Flap should give a positive upward velocity
    assert bird.vy > initial_velocity
    assert bird.alive is True


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    
    # Velocity should decrease due to gravity (negative acceleration)
    assert bird.vy < initial_velocity
    assert bird.vy == initial_velocity - gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x = bird.x
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Set a positive velocity to move bird down
    bird.vy = 5.0
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + bird.vy
    assert bird.vy == initial_velocity + 0.0  # No gravity applied here


def test_bird_bounds():
    """Test Bird bounding box calculation."""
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
    """Test Pipe gap boundaries calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 175.0  # bottom
    
    # Lower pipe rect (from gap_bottom to world_height)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 325.0  # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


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
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=50.0, width=30, height=20)  # Near top boundary
    
    # Should collide with top boundary
    assert bird_hits_boundary(bird, 600) is True
    
    bird.y = 550.0  # Near bottom boundary
    # Should collide with bottom boundary
    assert bird_hits_boundary(bird, 600) is True
    
    bird.y = 300.0  # Middle of screen
    # Should not collide
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should hit upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird above pipe
    bird.y = 100.0
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Move bird below pipe
    bird.y = 400.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization with default parameters."""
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
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    
    game.step()
    
    # Bird should fall due to gravity
    state = game.get_state()
    assert state['bird']['y'] > initial_state['bird']['y']
    assert state['state'] == 'running'


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_velocity = game.bird.vy
    
    game.flap()
    
    # Velocity should increase (positive impulse)
    assert game.bird.vy > initial_velocity


def test_game_step_with_pipe_collision():
    """Test game step with bird colliding with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird near the pipe
    game.bird.x = 100
    game.bird.y = 300
    
    # Step until collision occurs
    while game.state == 'running':
        game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test game step with bird colliding with boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird near the top boundary
    game.bird.y = 0
    
    # Apply gravity to make it hit boundary
    game.bird.vy = -1.0  # Move up initially
    game.bird.apply_gravity(0.5)
    
    # Step until collision occurs
    while game.state == 'running':
        game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird so it passes through the pipe
    game.bird.x = 150  # Beyond the pipe's x position
    game.bird.y = 300  # At the gap center
    
    # Ensure the bird hasn't been scored yet
    assert pipe.scored is False
    
    # Step until the bird passes the pipe
    while not pipe.scored:
        game.step()
    
    # Bird should have passed the pipe and scored
    assert pipe.scored is True
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add some pipes
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=200, width=60, gap_y=300, gap_size=150)
    
    # Move bird and score
    game.bird.x = 150
    game.bird.y = 300
    game.score = 5
    
    # Set game to game_over state
    game.state = 'game_over'
    
    # Reset the game
    game.reset()
    
    # Check all reset conditions
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 150
    game.bird.y = 300
    
    # Step until pipe is gone and bird has moved past it
    while game.state != 'completed':
        game.step()
    
    assert game.state == 'completed'