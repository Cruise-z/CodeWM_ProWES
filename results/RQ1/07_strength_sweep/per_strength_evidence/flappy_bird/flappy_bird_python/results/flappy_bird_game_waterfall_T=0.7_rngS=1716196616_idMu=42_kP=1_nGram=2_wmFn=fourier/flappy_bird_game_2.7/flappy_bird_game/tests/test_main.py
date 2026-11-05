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
    game.bird.x = 100
    game.bird.y = 100
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Ensure bird won't flap
    game.bird.vy = 0
    
    # Step the game
    game.step()
    
    # Check that game ended due to collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test that scoring works when bird passes a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 140  # Just past the pipe's x position
    game.bird.y = 250  # Within the gap
    
    # Step multiple times to allow scoring
    for _ in range(5):
        game.step()
    
    # Check that score increased
    assert game.score == 1


def test_game_reset():
    """Test that game reset restores initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and score points
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 140
    game.bird.y = 250
    
    # Step to score
    for _ in range(5):
        game.step()
    
    # Reset game
    game.reset()
    
    # Check that game was reset properly
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_get_state():
    """Test that get_state returns the correct data structure."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    state = game.get_state()
    
    # Check that state has required keys
    assert 'score' in state
    assert 'bird' in state
    assert 'pipes' in state
    assert 'state' in state
    
    # Check bird data
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    
    # Check pipe data
    assert len(state['pipes']) == 1
    assert 'x' in state['pipes'][0]
    assert 'width' in state['pipes'][0]
    assert 'gap_y' in state['pipes'][0]
    assert 'gap_size' in state['pipes'][0]
    
    # Check game state
    assert state['state'] == 'running'


def test_collision_detection():
    """Test collision detection functions directly."""
    from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe
    
    # Create a bird
    bird = Bird(x=100, y=100, width=30, height=20)
    
    # Test boundary collision (top)
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision (bottom)
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True
    
    # Test no boundary collision
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False
    
    # Create a pipe
    pipe = Pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Test pipe collision (upper part)
    bird.y = 150
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test pipe collision (lower part)
    bird.y = 400
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test no pipe collision
    bird.y = 250
    assert bird_hits_pipe(bird, pipe, 600) is False