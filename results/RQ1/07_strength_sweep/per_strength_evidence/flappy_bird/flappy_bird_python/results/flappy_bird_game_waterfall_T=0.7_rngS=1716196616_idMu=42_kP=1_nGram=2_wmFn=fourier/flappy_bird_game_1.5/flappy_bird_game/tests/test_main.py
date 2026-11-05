"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_initialization():
    """Test that the game initializes correctly with given parameters."""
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
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_bird_initialization():
    """Test that the bird initializes correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that the bird flaps correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_velocity - bird.flap_impulse
    assert bird.alive is True
    assert bird.collided is False


def test_bird_apply_gravity():
    """Test that the bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_velocity + 0.5
    assert bird.alive is True
    assert bird.collided is False


def test_bird_update_position():
    """Test that the bird updates its position correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x = bird.x
    initial_y = bird.y
    initial_velocity = bird.vy
    
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity
    assert bird.vy == initial_velocity


def test_bird_bounds():
    """Test that the bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test that the pipe initializes correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that the pipe moves correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_gap_bounds():
    """Test that the pipe gap bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that the pipe body regions calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    expected_upper_bottom = 250 - 150 / 2
    expected_lower_top = 250 + 150 / 2
    
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == expected_upper_bottom  # bottom
    
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == expected_lower_top  # top
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_add_pipe():
    """Test that pipes can be added to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_step_without_collision():
    """Test a game step without any collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    initial_bird_y = game.bird.y
    initial_bird_velocity = game.bird.vy
    initial_pipe_x = game.pipes[0].x
    
    # Perform one step
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    assert game.bird.vy > initial_bird_velocity
    
    # Pipe should move left
    assert game.pipes[0].x < initial_pipe_x
    
    # No collisions or scoring yet
    assert game.score == 0
    assert game.state == 'running'


def test_step_with_collision():
    """Test a game step where the bird collides with the ground."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Place bird low enough to hit the ground quickly
    game.bird.y = 590
    
    # Perform one step
    game.step()
    
    # Should be game over due to collision with ground
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_step_with_pipe_collision():
    """Test a game step where the bird collides with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Add a pipe that will collide with bird
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Position bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 290
    
    # Perform one step
    game.step()
    
    # Should be game over due to collision with pipe
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_scoring():
    """Test that scoring works correctly when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move the pipe so bird passes it
    pipe.x = 50
    # Position bird to pass the pipe
    game.bird.x = 110
    game.bird.y = 290
    
    # Perform one step
    game.step()
    
    # Should have scored
    assert game.score == 1
    assert pipe.scored is True


def test_reset():
    """Test that the game resets correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.bird.y = 590
    game.step()
    
    # Reset the game
    game.reset()
    
    # Check that everything is reset
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_get_state():
    """Test that get_state returns the correct information."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.bird.y = 590
    game.step()
    
    state = game.get_state()
    
    assert state['score'] == 0
    assert state['state'] == 'game_over'
    assert 'bird' in state
    assert 'pipes' in state