"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that Game initializes correctly with given parameters."""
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
    assert game.end_when_no_pipes is False


def test_bird_initialization():
    """Test that Bird initializes correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies the correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Store initial velocity
    initial_vy = bird.vy
    
    # Apply flap
    bird.flap()
    
    # Check that velocity changed by flap impulse
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird apply_gravity increases velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Store initial velocity
    initial_vy = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Check that velocity increased by gravity
    assert bird.vy == initial_vy + 0.5


def test_bird_update_position():
    """Test that Bird update_position updates position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 5.0
    
    # Store initial position
    initial_x = bird.x
    initial_y = bird.y
    
    # Update position
    bird.update_position()
    
    # Check that position changed by velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + 5.0


def test_bird_bounds():
    """Test that Bird bounds returns correct coordinates."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test that Bird reset restores initial position."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Move bird
    bird.x = 200
    bird.y = 400
    bird.vy = 5.0
    
    # Reset bird
    bird.reset(150, 350)
    
    assert bird.x == 150
    assert bird.y == 350
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test that Pipe initializes correctly."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe move correctly updates x position."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Store initial position
    initial_x = pipe.x
    
    # Move pipe
    pipe.move(-3.0)
    
    # Check that position changed
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test that Pipe gap_bounds returns correct gap coordinates."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe body_regions returns correct pipe body rectangles."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Test with world height of 600
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (200, 0, 250, 175)  # (left, top, right, bottom)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (200, 425, 250, 600)  # (left, top, right, bottom)
    assert lower_rect == expected_lower


def test_add_pipe():
    """Test that Game add_pipe correctly adds a pipe."""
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
    """Test that Game step works correctly without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Store initial state
    initial_score = game.score
    initial_bird_y = game.bird.y
    
    # Step the game
    game.step()
    
    # Check that bird moved due to gravity
    assert game.bird.y > initial_bird_y
    # Check that score didn't change
    assert game.score == initial_score
    # Check that game is still running
    assert game.state == 'running'


def test_game_flap():
    """Test that Game flap correctly applies flap to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Store initial velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Check that velocity changed
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_reset():
    """Test that Game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and modify game state
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.bird.x = 150
    game.bird.y = 350
    game.bird.vy = 5.0
    game.score = 10
    
    # Reset game
    game.reset()
    
    # Check that game state was restored
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test that Game get_state returns correct dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert state['world_width'] == 400
    assert state['world_height'] == 600
    assert state['gravity'] == 0.5
    assert state['pipe_speed'] == 3.0
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0.0
    assert state['bird']['width'] == 30
    assert state['bird']['height'] == 20
    assert state['bird']['alive'] is True
    assert state['bird']['collided'] is False
    assert state['pipes'][0]['x'] == 200
    assert state['pipes'][0]['width'] == 50
    assert state['pipes'][0]['gap_y'] == 250
    assert state['pipes'][0]['gap_size'] == 150
    assert state['pipes'][0]['active'] is True
    assert state['pipes'][0]['scored'] is False
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_game_boundary_collision():
    """Test that Game detects boundary collisions correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 600
    
    # Step game to trigger collision check
    game.step()
    
    # Check that game is over and bird collided
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_pipe_collision():
    """Test that Game detects pipe collisions correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will collide with bird
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120  # Inside pipe horizontally
    game.bird.y = 250  # Inside pipe vertically (in gap)
    
    # Step game to trigger collision check
    game.step()
    
    # Check that game is over and bird collided
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test that Game scores correctly when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Position bird to pass pipe
    game.bird.x = 250  # Past pipe edge
    
    # Step game to trigger scoring check
    game.step()
    
    # Check that score increased
    assert game.score == 1
    assert pipe.scored is True


def test_game_completion():
    """Test that Game completes when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and then move it off screen
    pipe = game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move pipe off screen
    pipe.x = -100
    
    # Step game to trigger completion check
    game.step()
    
    # Check that game is completed
    assert game.state == 'completed'