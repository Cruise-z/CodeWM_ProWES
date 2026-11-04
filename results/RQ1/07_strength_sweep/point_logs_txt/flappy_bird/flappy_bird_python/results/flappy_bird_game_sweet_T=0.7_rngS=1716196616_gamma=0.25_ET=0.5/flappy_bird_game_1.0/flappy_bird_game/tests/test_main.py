"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_game_initialization():
    """Test that Game initializes correctly with given parameters."""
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
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_bird_initialization():
    """Test that Bird initializes correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_vy + 0.5


def test_bird_update_position():
    """Test that Bird updates position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    
    initial_y = bird.y
    bird.update_position()
    
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test that Pipe initializes correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe moves horizontally."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test that Pipe gap bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe body regions calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300, 0, 350, 175)  # (left, top, right, bottom)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300, 425, 350, 600)  # (left, top, right, bottom)
    assert lower_rect == expected_lower


def test_collision_boundary():
    """Test boundary collision detection."""
    # Bird above world
    bird = Bird(x=100, y=-10, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below world
    bird = Bird(x=100, y=610, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within world
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_pipe():
    """Test pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=320, y=100, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=500, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap
    bird = Bird(x=320, y=250, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_step_without_collision():
    """Test Game step without collisions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step the game
    game.step()
    
    # Check bird moved due to gravity
    assert game.bird.y > 300  # Bird should have fallen
    assert game.bird.vy > 0   # Bird should have positive velocity
    
    # Check pipe moved
    assert game.pipes[0].x < 300  # Pipe should have moved left
    
    # State should still be running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0


def test_game_flap_and_step():
    """Test Game flap and step interaction."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Initial position and velocity
    initial_y = game.bird.y
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Check velocity changed
    assert game.bird.vy < initial_vy
    
    # Step to apply new velocity
    game.step()
    
    # Position should change
    assert game.bird.y < initial_y


def test_game_scoring():
    """Test game scoring when bird passes a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 350  # Past the pipe's right edge
    game.bird.y = 250  # Within the gap
    
    # Step until scoring occurs
    for _ in range(10):
        game.step()
        if game.score > 0:
            break
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game detects collision properly."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that bird will hit
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 100  # Above pipe
    
    # Step until collision
    for _ in range(10):
        game.step()
        if game.state != 'running':
            break
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.bird.x = 350
    game.bird.y = 250
    
    # Step to score
    for _ in range(10):
        game.step()
        if game.score > 0:
            break
    
    # Store initial state
    initial_score = game.score
    initial_bird_pos = (game.bird.x, game.bird.y)
    
    # Reset game
    game.reset()
    
    # Check everything is reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.bird.x == initial_bird_pos[0]
    assert game.bird.y == initial_bird_pos[1]


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Configure to end when no pipes
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    game.pipes[0].x = -100  # Move pipe off screen
    
    # Step until pipe is removed
    for _ in range(20):
        game.step()
        if len(game.pipes) == 0:
            break
    
    # Game should be completed
    assert game.state == 'completed'