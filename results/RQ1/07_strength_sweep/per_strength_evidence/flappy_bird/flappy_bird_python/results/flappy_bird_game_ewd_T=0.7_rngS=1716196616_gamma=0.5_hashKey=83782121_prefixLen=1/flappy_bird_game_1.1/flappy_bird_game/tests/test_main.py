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
    """Test that Bird apply_gravity correctly updates velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_vy + 0.5


def test_bird_update_position():
    """Test that Bird update_position correctly updates position."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_x, initial_y = bird.x, bird.y
    initial_vy = bird.vy
    
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test that Bird reset restores initial conditions."""
    bird = Bird(x=100, y=300, width=30, height=30)
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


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
    """Test that Pipe move correctly updates x position."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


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
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test that rectangle intersection works correctly."""
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert not bird_hits_pipe._rects_intersect(rect1, rect2)
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert bird_hits_pipe._rects_intersect(rect1, rect2)
    
    # One inside another
    rect1 = (0, 0, 20, 20)
    rect2 = (5, 5, 15, 15)
    assert bird_hits_pipe._rects_intersect(rect1, rect2)


def test_bird_hits_boundary():
    """Test boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_bird_hits_pipe():
    """Test pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=320, y=150, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=450, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide with pipe
    bird = Bird(x=320, y=300, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_step_without_pipes():
    """Test game step when no pipes are present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add bird at initial position
    bird = game.bird
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert bird.vy == initial_vy + game.gravity
    assert bird.y == initial_y + bird.vy


def test_game_step_with_pipes():
    """Test game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Get initial state
    initial_x = pipe.x
    initial_y = game.bird.y
    initial_vy = game.bird.vy
    
    # Step the game
    game.step()
    
    # Pipe should have moved
    assert pipe.x == initial_x - game.pipe_speed
    
    # Bird should have fallen due to gravity
    assert game.bird.vy == initial_vy + game.gravity
    assert game.bird.y == initial_y + game.bird.vy


def test_game_flap():
    """Test that flap correctly applies impulse to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Get initial velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Bird should have upward velocity
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_add_pipe():
    """Test that add_pipe correctly adds a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Check pipe was added
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_scoring():
    """Test that scoring works correctly when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 350  # Past the pipe's right edge
    game.bird.y = 250  # In the gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test that game correctly detects collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 130  # Inside the pipe horizontally
    game.bird.y = 250  # Inside the pipe vertically (upper part)
    
    # Step to detect collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test that reset restores game to initial state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Modify game state
    game.score = 10
    game.state = 'game_over'
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 200
    game.bird.y = 200
    game.bird.vy = 5
    
    # Reset
    game.reset()
    
    # Check all values are reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test that get_state returns correct dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    # Check all keys are present
    assert 'score' in state
    assert 'game_over' in state
    assert 'completed' in state
    assert 'bird' in state
    assert 'pipes' in state
    
    # Check values
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['bird']['alive'] is True
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 300
    assert state['pipes'][0]['active'] is True
    assert state['pipes'][0]['scored'] is False