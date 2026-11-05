"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird apply_gravity increases velocity correctly."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_vy + 0.5


def test_bird_update_position():
    """Test that Bird update_position correctly updates position."""
    bird = Bird(x=100, y=300, width=30, height=30)
    bird.vy = 5.0
    
    bird.update_position()
    
    assert bird.y == 305.0


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe move correctly updates position."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    pipe.move(-3.0)
    
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test that Pipe gap_bounds calculation is correct."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe body_regions calculation is correct."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300, 0, 360, 175)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300, 425, 360, 600)
    assert lower_rect == expected_lower


def test_collision_boundary():
    """Test that bird_hits_boundary correctly detects boundary collisions."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_pipe():
    """Test that bird_hits_pipe correctly detects pipe collisions."""
    # Bird collides with upper pipe
    bird = Bird(x=320, y=170, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=430, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide with pipe (in gap)
    bird = Bird(x=320, y=275, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_step_without_pipes():
    """Test that Game step works correctly without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add bird to game manually since we're not calling add_pipe
    game.bird.x = 100
    game.bird.y = 300
    game.bird.vy = 0
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.state == 'running'


def test_game_add_pipe():
    """Test that Game add_pipe correctly adds pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_flap():
    """Test that Game flap correctly applies flap to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_vy = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test that Game scoring works correctly when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 350  # Past the pipe's x position
    game.bird.y = 275  # In the gap
    
    # Step the game multiple times to trigger scoring
    for _ in range(10):
        game.step()
    
    # Bird should have passed the pipe and scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test that Game correctly detects collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 320
    game.bird.y = 170  # Upper pipe collision
    
    # Step the game
    game.step()
    
    # Game should be over due to collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test that Game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Modify game state
    game.score = 10
    game.state = 'game_over'
    game.bird.x = 100
    game.bird.y = 100
    game.bird.vy = 5.0
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    pipe.scored = True
    
    # Reset the game
    game.reset()
    
    # Check that all values are reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300  # Default bird position
    assert game.bird.vy == 0   # Default bird velocity
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test that Game get_state returns correct dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    assert 'score' in state
    assert 'game_over' in state
    assert 'completed' in state
    assert 'bird' in state
    assert 'pipes' in state
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    assert 'alive' in state['bird']
    assert 'collided' in state['bird']
    assert isinstance(state['pipes'], list)