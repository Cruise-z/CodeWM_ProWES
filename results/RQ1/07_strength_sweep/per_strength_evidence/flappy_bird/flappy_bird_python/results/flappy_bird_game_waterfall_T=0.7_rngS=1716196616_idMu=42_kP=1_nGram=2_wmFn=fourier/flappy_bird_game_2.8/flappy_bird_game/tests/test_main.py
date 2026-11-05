"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

import pytest
from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that Game initializes with correct default values."""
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


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies the correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply flap
    bird.flap()
    
    # Check that velocity changed by flap impulse
    expected_velocity = initial_velocity - bird.flap_impulse
    assert bird.vy == expected_velocity


def test_bird_apply_gravity():
    """Test that Bird apply_gravity increases velocity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Check that velocity increased by gravity
    expected_velocity = initial_velocity + 0.5
    assert bird.vy == expected_velocity


def test_bird_update_position():
    """Test that Bird update_position correctly updates y position."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Check that y position changed by velocity
    expected_y = initial_y + initial_velocity
    assert bird.y == expected_y


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe move correctly updates x position."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe
    pipe.move(-2.0)
    
    # Check that x position decreased by move distance
    expected_x = initial_x - 2.0
    assert pipe.x == expected_x


def test_pipe_gap_bounds():
    """Test that Pipe gap_bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test that Pipe body_regions calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect: (x, 0, width, gap_y)
    assert upper_rect == (300, 0, 50, 200)
    
    # Lower pipe rect: (x, gap_y + gap_size, width, world_height - (gap_y + gap_size))
    assert lower_rect == (300, 350, 50, 250)


def test_add_pipe():
    """Test that adding a pipe works correctly."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    new_pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Check that pipe was added correctly
    assert len(game.pipes) == 1
    assert game.pipes[0] is new_pipe
    assert new_pipe.x == 300
    assert new_pipe.width == 50
    assert new_pipe.gap_y == 200
    assert new_pipe.gap_size == 150


def test_game_step_without_collision():
    """Test a single game step with no collisions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    initial_score = game.score
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    initial_pipe_x = game.pipes[0].x
    
    # Step the game
    game.step()
    
    # Check that game progressed correctly
    assert game.score == initial_score
    assert game.bird.y != initial_bird_y  # Bird should have moved
    assert game.bird.vy == initial_bird_vy + game.gravity  # Velocity should increase
    assert game.pipes[0].x == initial_pipe_x - game.pipe_speed  # Pipe should have moved


def test_game_step_with_collision():
    """Test a game step that results in a collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Place bird at collision position
    game.bird.y = 590  # Near bottom boundary
    game.bird.vy = 0
    
    # Add a pipe that will collide
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Make sure the pipe is active and not scored
    game.pipes[0].active = True
    game.pipes[0].scored = False
    
    # Step the game
    game.step()
    
    # Check that game ended due to collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test that scoring works correctly when bird passes a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass through the pipe gap
    game.bird.x = 320  # Just past the pipe's x position
    game.bird.y = 275  # Middle of gap
    
    # Ensure pipe is active and not yet scored
    game.pipes[0].active = True
    game.pipes[0].scored = False
    
    # Step the game
    game.step()
    
    # Check that score increased
    assert game.score == 1
    assert game.pipes[0].scored is True


def test_game_reset():
    """Test that game reset restores initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and score some points
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.y = 200
    game.bird.vy = 10
    game.score = 5
    
    # Reset game
    game.reset()
    
    # Check that game was reset properly
    assert game.bird.y == 300  # Default bird position
    assert game.bird.vy == 0   # Default velocity
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_completion():
    """Test that game completes when no pipes remain."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Set end_when_no_pipes to True
    game.end_when_no_pipes = True
    
    # Remove all pipes (they're inactive by default)
    # But make sure there's an active pipe for a bit
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.pipes[0].active = False  # Make it inactive
    
    # Step the game
    game.step()
    
    # Check that game completed since there are no active pipes
    assert game.state == 'completed'


def test_bird_boundary_collision_top():
    """Test that Bird collides with top boundary."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Position bird at top boundary
    game.bird.y = 0
    game.bird.vy = -1  # Moving up
    
    # Step game
    game.step()
    
    # Check that game ended due to boundary collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_bird_boundary_collision_bottom():
    """Test that Bird collides with bottom boundary."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Position bird at bottom boundary
    game.bird.y = 580  # Bird height is 20, so 600-20=580
    game.bird.vy = 1   # Moving down
    
    # Step game
    game.step()
    
    # Check that game ended due to boundary collision
    assert game.state == 'game_over'
    assert game.bird.collided is True