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
    """Test that Bird update_position correctly updates position."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Check that position changed based on velocity
    expected_x = initial_x + 0
    expected_y = initial_y + initial_velocity
    assert bird.x == expected_x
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
    
    # Check that x position decreased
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
    
    # Lower pipe rect: (x, gap_y + gap_size, width, world_height)
    assert lower_rect == (300, 350, 50, 600)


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
    """Test that game step works without collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that won't cause immediate collision
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    initial_score = game.score
    initial_bird_y = game.bird.y
    
    # Step the game
    game.step()
    
    # Check that score didn't change
    assert game.score == initial_score
    
    # Check that bird position changed due to gravity
    assert game.bird.y > initial_bird_y
    
    # Check that game is still running
    assert game.state == 'running'


def test_game_step_with_boundary_collision():
    """Test that game detects boundary collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Position bird near bottom boundary to trigger collision
    game.bird.y = 590
    game.bird.vy = 0
    
    # Step the game
    game.step()
    
    # Check that game is over due to boundary collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_pipe_collision():
    """Test that game detects pipe collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that will collide with bird
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    # Position bird to collide with pipe
    game.bird.x = 160
    game.bird.y = 250
    
    # Step the game
    game.step()
    
    # Check that game is over due to pipe collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test that game flap correctly applies flap to bird."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Check that velocity changed due to flap
    expected_velocity = initial_velocity - game.bird.flap_impulse
    assert game.bird.vy == expected_velocity


def test_scoring_when_passing_pipe():
    """Test that game scores when bird passes a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Position bird just before pipe (but not colliding)
    game.bird.x = 190
    game.bird.y = 250
    
    # Ensure pipe is active
    assert pipe.active is True
    assert pipe.scored is False
    
    # Step game to pass pipe
    game.step()
    
    # Check that score increased and pipe marked as scored
    assert game.score == 1
    assert pipe.scored is True
    assert pipe.active is False


def test_reset_game():
    """Test that game reset restores initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 160
    game.bird.y = 250
    game.bird.vy = 10
    game.score = 5
    
    # Reset game
    game.reset()
    
    # Check that game state is reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_get_state():
    """Test that get_state returns correct information."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    state = game.get_state()
    
    # Check structure of returned dictionary
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check bird data
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['bird']['alive'] is True
    
    # Check pipe data
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 300
    assert state['pipes'][0]['width'] == 50
    assert state['pipes'][0]['gap_y'] == 200
    assert state['pipes'][0]['gap_size'] == 150
    
    # Check other data
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_deterministic_behavior():
    """Test that game behaves deterministically."""
    # Create two identical games
    game1 = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    game2 = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add same pipes to both games
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Run both games through same sequence of actions
    for i in range(5):
        if i % 2 == 0:
            game1.flap()
            game2.flap()
        
        game1.step()
        game2.step()
        
        # Compare states after each step
        state1 = game1.get_state()
        state2 = game2.get_state()
        
        assert state1['bird']['x'] == state2['bird']['x']
        assert state1['bird']['y'] == state2['bird']['y']
        assert state1['bird']['vy'] == state2['bird']['vy']
        assert state1['score'] == state2['score']
        assert state1['state'] == state2['state']