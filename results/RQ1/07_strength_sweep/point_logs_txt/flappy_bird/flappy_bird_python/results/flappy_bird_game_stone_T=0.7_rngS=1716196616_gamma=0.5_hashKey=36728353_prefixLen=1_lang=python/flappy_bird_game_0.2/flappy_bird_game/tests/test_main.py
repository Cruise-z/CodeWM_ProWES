"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game mechanics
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


def test_bird_initialization_and_physics():
    """Test Bird initialization and basic physics behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Test initial state
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    
    # Test flap impulse
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse
    
    # Test gravity application
    bird.apply_gravity(0.5)
    assert bird.vy == initial_vy - bird.flap_impulse + 0.5
    
    # Test position update
    original_x, original_y = bird.x, bird.y
    bird.update_position()
    assert bird.x == original_x
    assert bird.y == original_y + bird.vy
    
    # Test bounds calculation
    left, top, right, bottom = bird.bounds()
    assert left == bird.x
    assert top == bird.y
    assert right == bird.x + bird.width
    assert bottom == bird.y + bird.height
    
    # Test reset
    bird.reset(50, 150)
    assert bird.x == 50
    assert bird.y == 150
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization_and_movement():
    """Test Pipe initialization and movement behavior."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Test initial state
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Test movement
    original_x = pipe.x
    pipe.move(-2.0)
    assert pipe.x == original_x - 2.0
    
    # Test gap bounds calculation
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == pipe.gap_y - pipe.gap_size / 2
    assert gap_bottom == pipe.gap_y + pipe.gap_size / 2
    
    # Test body regions calculation
    upper_rect, lower_rect = pipe.body_regions(600)
    expected_upper_bottom = gap_top
    expected_lower_top = gap_bottom
    assert upper_rect[0] == pipe.x  # left
    assert upper_rect[1] == 0       # top
    assert upper_rect[2] == pipe.x + pipe.width  # right
    assert upper_rect[3] == expected_upper_bottom  # bottom
    
    assert lower_rect[0] == pipe.x  # left
    assert lower_rect[1] == expected_lower_top  # top
    assert lower_rect[2] == pipe.x + pipe.width  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_detection():
    """Test collision detection functions."""
    # Test bird hits boundary
    bird = Bird(x=100, y=50, width=30, height=20)
    
    # Bird hitting bottom boundary
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird not hitting boundary
    bird.y = 100
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hitting top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True
    
    # Test rectangle intersection
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    rect_c = (0, 0, 5, 5)
    rect_d = (6, 6, 10, 10)
    assert rects_intersect(rect_c, rect_d) is False
    
    # Test bird hits pipe
    bird = Bird(x=50, y=250, width=30, height=20)
    pipe = Pipe(x=40, width=50, gap_y=200, gap_size=150)
    
    # Bird collides with upper pipe region
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird to safe area
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization and basic setup."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Test initial state
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True
    assert len(game.pipes) == 0
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300  # Default bird position
    assert game.bird.alive is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Verify pipe was added correctly
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_with_gravity():
    """Test game stepping with gravity applied."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Get initial bird position
    initial_y = game.bird.y
    initial_vy = game.bird.vy
    
    # Step the game
    game.step()
    
    # Verify gravity was applied
    assert game.bird.vy == initial_vy + game.gravity
    assert game.bird.y == initial_y + game.bird.vy


def test_game_flap():
    """Test bird flapping behavior."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Get initial velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Verify flap impulse was applied
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that the bird will pass
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 150  # Past the pipe's x position
    
    # Step to trigger scoring check
    game.step()
    
    # Bird should have passed the pipe and been scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection during gameplay."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 100
    game.bird.y = 180
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over due to collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 150  # Pass the pipe
    game.step()
    assert game.score == 1
    
    # Reset game
    game.reset()
    
    # Verify reset conditions
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    pipe.move(-1000)  # Move far off-screen
    
    # Step to trigger completion check
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'