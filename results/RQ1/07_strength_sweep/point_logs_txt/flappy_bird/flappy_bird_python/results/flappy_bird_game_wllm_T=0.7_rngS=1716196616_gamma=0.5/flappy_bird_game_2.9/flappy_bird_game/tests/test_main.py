"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
using pytest.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Flap should apply upward impulse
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
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    assert bird.x == initial_x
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
    bird.vy = 5.0
    bird.alive = False
    
    # Reset bird
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and basic properties."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    u_left, u_top, u_right, u_bottom = upper_rect
    assert u_left == 200
    assert u_top == 0
    assert u_right == 250
    assert u_bottom == 175  # gap_y - gap_size/2
    
    # Lower pipe region
    l_left, l_top, l_right, l_bottom = lower_rect
    assert l_left == 200
    assert l_top == 425  # gap_y + gap_size/2
    assert l_right == 250
    assert l_bottom == 600


def test_game_initialization():
    """Test Game initialization."""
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
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game step without collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Step the game
    game.step()
    
    # Bird should have fallen due to gravity
    assert game.bird.y > 300  # Initial y position
    assert game.state == 'running'


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Flap the bird
    game.flap()
    
    # Bird velocity should be negative (upward)
    assert game.bird.vy < 0


def test_game_bird_boundary_collision():
    """Test bird collision with world boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to bottom boundary
    game.bird.y = 600 - game.bird.height
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over due to boundary collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_pipe_collision():
    """Test bird collision with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Place a pipe that will collide with bird
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 100
    game.bird.y = 300
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over due to pipe collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 150
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    game.bird.x = 150
    game.step()  # This should score
    
    # Reset the game
    game.reset()
    
    # Game should be in initial state
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird x
    assert game.bird.y == 300  # Default bird y
    assert game.pipes == []


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    expected_keys = {'score', 'game_over', 'completed', 'bird', 'pipes'}
    assert set(state.keys()) >= expected_keys
    
    # Check bird data
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    
    # Check pipes data
    assert isinstance(state['pipes'], list)


def test_deterministic_behavior():
    """Test that the game behaves deterministically."""
    # Create two identical games
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add identical pipes to both games
    game1.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game2.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Step both games identically
    for _ in range(5):
        game1.step()
        game2.step()
    
    # States should be identical
    state1 = game1.get_state()
    state2 = game2.get_state()
    
    assert state1['score'] == state2['score']
    assert state1['game_over'] == state2['game_over']
    assert state1['bird']['x'] == state2['bird']['x']
    assert state1['bird']['y'] == state2['bird']['y']
    assert state1['bird']['vy'] == state2['bird']['vy']