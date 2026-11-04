"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game.
"""

import pytest
from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_game_initialization():
    """Test that the game initializes with correct default values."""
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
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_bird_initialization():
    """Test that the bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that the bird flaps correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Flap should increase velocity
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that the bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == initial_velocity + 0.5


def test_bird_update_position():
    """Test that the bird updates its position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test that the bird's bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test that the pipe initializes with correct values."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that the pipe moves correctly."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    # Move the pipe
    pipe.move(-2.0)
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test that the pipe gap bounds calculation is correct."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test that the pipe body regions calculation is correct."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 200  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 250  # right
    assert upper_rect[3] == 200  # bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 200  # left
    assert lower_rect[1] == 350  # top
    assert lower_rect[2] == 250  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_detection_boundary():
    """Test that collision detection with boundaries works correctly."""
    # Bird hitting bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Bird not hitting boundary
    bird = Bird(x=100, y=100, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is False


def test_collision_detection_pipe():
    """Test that collision detection with pipes works correctly."""
    # Bird colliding with upper pipe
    bird = Bird(x=210, y=150, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True
    
    # Bird not colliding with pipe
    bird = Bird(x=210, y=300, width=30, height=20)
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is False


def test_game_step_with_no_pipes():
    """Test that game step works with no pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Initial state
    assert game.state == "running"
    assert game.score == 0
    
    # Step the game
    game.step()
    
    # State should remain running
    assert game.state == "running"
    assert game.score == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_step_with_pipes_and_collision():
    """Test that game step handles pipe collision correctly."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that will cause collision
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 160
    game.bird.y = 200
    
    # Step the game - should trigger collision
    game.step()
    
    # Game should be over due to collision
    assert game.state == "game_over"
    assert game.bird.collided is True
    assert game.bird.alive is False


def test_game_step_scoring():
    """Test that game step properly handles scoring."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that will be passed
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass pipe (but before it)
    game.bird.x = 140
    game.bird.y = 300
    
    # Step to score
    game.step()
    
    # Score should be zero before passing
    assert game.score == 0
    
    # Now move bird past the pipe
    game.bird.x = 200
    
    # Step to score
    game.step()
    
    # Score should now be 1
    assert game.score == 1


def test_game_reset():
    """Test that game reset restores initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes and score points
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=300, width=50, gap_y=150, gap_size=150)
    game.bird.x = 200
    game.bird.y = 300
    
    # Make sure we're in a running state with some score
    game.score = 1
    game.state = "game_over"
    game.bird.collided = True
    game.bird.alive = False
    
    # Reset game
    game.reset()
    
    # All values should return to defaults
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_flap_functionality():
    """Test that game flap functionality works correctly."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    initial_velocity = game.bird.vy
    
    # Flap the bird
    game.flap()
    
    # Velocity should have changed
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse