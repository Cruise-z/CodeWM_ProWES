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
    assert game.end_when_no_pipes is False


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
    assert bird.flap_impulse == -8.0


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Store initial velocity
    initial_velocity = bird.vy
    
    # Perform flap
    bird.flap()
    
    # Check that velocity changed by flap impulse
    assert bird.vy == initial_velocity + bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Check that velocity increased by gravity
    assert bird.vy == initial_velocity + 0.5


def test_bird_update_position():
    """Test that Bird updates position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Check that position changed by velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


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
    """Test that Pipe moves horizontally correctly."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe
    pipe.move(-2.0)
    
    # Check that x decreased by move distance
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test that Pipe gap bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test that Pipe body regions calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region: (x, 0, x+width, gap_y)
    assert upper_rect == (300, 0, 350, 200)
    
    # Lower pipe region: (x, gap_y+gap_size, x+width, world_height)
    assert lower_rect == (300, 350, 350, 600)


def test_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    added_pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Check that pipe was added correctly
    assert len(game.pipes) == 1
    assert game.pipes[0] is added_pipe
    assert added_pipe.x == 300
    assert added_pipe.width == 50
    assert added_pipe.gap_y == 200
    assert added_pipe.gap_size == 150
    assert added_pipe.active is True
    assert added_pipe.scored is False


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
    
    # Store initial values
    initial_score = game.score
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    initial_pipe_x = game.pipes[0].x
    
    # Step the game
    game.step()
    
    # Check that game progressed correctly
    assert game.score == initial_score
    assert game.bird.y != initial_bird_y  # Bird should move due to gravity
    assert game.bird.vy != initial_bird_vy  # Bird's velocity should change
    assert game.pipes[0].x != initial_pipe_x  # Pipe should move left
    assert game.state == 'running'


def test_game_step_with_boundary_collision():
    """Test a game step that results in boundary collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Position bird at the bottom to cause collision
    game.bird.y = 600
    game.bird.vy = 0
    
    # Step the game
    game.step()
    
    # Check that game ended with collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_pipe_collision():
    """Test a game step that results in pipe collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Place bird close to a pipe
    game.bird.x = 300
    game.bird.y = 200
    
    # Add a pipe that will collide
    game.add_pipe(x=300, width=50, gap_y=150, gap_size=150)
    
    # Step the game
    game.step()
    
    # Check that game ended with collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test that scoring works correctly when bird passes a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe (but before it's scored)
    game.bird.x = 320
    game.bird.y = 200
    
    # Step to trigger scoring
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
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 320
    game.bird.y = 200
    game.step()  # Trigger scoring
    
    # Store initial conditions
    initial_bird_pos = (game.bird.x, game.bird.y)
    initial_score = game.score
    initial_pipe_count = len(game.pipes)
    
    # Reset game
    game.reset()
    
    # Check that game was reset properly
    assert game.bird.x == initial_bird_pos[0]
    assert game.bird.y == initial_bird_pos[1]
    assert game.bird.vy == 0
    assert game.bird.collided is False
    assert game.bird.alive is True
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == initial_pipe_count
    assert game.pipes == []


def test_game_get_state():
    """Test that get_state returns correct information."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    # Check that state has correct structure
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
    pipe_data = state['pipes']
    assert isinstance(pipe_data, list)
    assert len(pipe_data) == 1
    
    # Check game state
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_flap_functionality():
    """Test that flap function works correctly."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Store initial velocity
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Check that velocity changed correctly
    expected_velocity = initial_velocity + game.bird.flap_impulse
    assert game.bird.vy == expected_velocity


def test_multiple_steps_and_collisions():
    """Test multiple game steps including collision scenarios."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that will cause collision
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Make bird fall quickly and hit pipe
    game.bird.y = 200
    game.bird.vy = 10.0
    
    # Run steps until collision
    while game.state == 'running':
        game.step()
    
    # Verify game ended with collision
    assert game.state == 'game_over'
    assert game.bird.collided is True