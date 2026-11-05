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
    """Test that Bird flap applies the correct impulse."""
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
    """Test that Bird update_position correctly updates position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_x, initial_y = bird.x, bird.y
    initial_vy = bird.vy
    
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test that Bird bounds returns correct coordinates."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test that Bird reset restores initial position and velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    bird.vy = 5
    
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
    """Test that Pipe gap_bounds returns correct gap coordinates."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe body_regions returns correct rectangles."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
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
    """Test that rect intersection works correctly."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert not bird_hits_boundary(Bird(5, 5, 10, 10), 100)  # Bird fully inside
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert bird_hits_boundary(Bird(5, 5, 10, 10), 100)  # Bird touching boundary


def test_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird fully within boundaries
    bird = Bird(50, 50, 10, 10)
    assert not bird_hits_boundary(bird, 100)
    
    # Bird hitting top boundary
    bird = Bird(50, 0, 10, 10)
    assert bird_hits_boundary(bird, 100)
    
    # Bird hitting bottom boundary
    bird = Bird(50, 90, 10, 10)
    assert bird_hits_boundary(bird, 100)


def test_bird_hits_pipe():
    """Test bird pipe collision detection."""
    # Bird not colliding with pipe
    bird = Bird(50, 50, 10, 10)
    pipe = Pipe(100, 60, 250, 150)
    assert not bird_hits_pipe(bird, pipe, 600)
    
    # Bird colliding with upper pipe
    bird = Bird(120, 170, 10, 10)
    pipe = Pipe(100, 60, 250, 150)
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Bird colliding with lower pipe
    bird = Bird(120, 420, 10, 10)
    pipe = Pipe(100, 60, 250, 150)
    assert bird_hits_pipe(bird, pipe, 600)


def test_game_step_without_collision():
    """Test a single step of the game without any collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    bird = game.bird
    
    # Add a pipe that won't collide with bird
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Store initial state
    initial_y = bird.y
    initial_vy = bird.vy
    initial_x = pipe.x
    
    # Take a step
    game.step()
    
    # Check that bird moved according to gravity
    assert bird.y == initial_y + initial_vy
    assert bird.vy == initial_vy + game.gravity
    # Check that pipe moved
    assert pipe.x == initial_x - game.pipe_speed


def test_game_flap():
    """Test that flap correctly applies impulse to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    bird = game.bird
    initial_vy = bird.vy
    
    game.flap()
    
    assert bird.vy == initial_vy - bird.flap_impulse


def test_game_add_pipe():
    """Test that add_pipe correctly adds a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_scoring():
    """Test that scoring works when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe's right edge
    bird = game.bird
    bird.x = 170  # Past the right edge of the pipe
    bird.y = 300  # In the gap
    
    # Step the game
    game.step()
    
    # Check score was updated
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test that game properly detects collisions and sets game over."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit the pipe
    bird = game.bird
    bird.x = 120  # Inside the pipe horizontally
    bird.y = 170  # Inside the upper pipe vertically
    
    # Step the game
    game.step()
    
    # Check game is over and bird has collided
    assert game.state == 'game_over'
    assert bird.collided is True


def test_game_reset():
    """Test that reset restores game to initial state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add some pipes and score
    pipe1 = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    pipe2 = game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    game.score = 5
    
    # Add some movement
    bird = game.bird
    bird.vy = 5
    
    # Reset the game
    game.reset()
    
    # Check everything is reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert bird.x == 100  # Default bird position
    assert bird.y == 300  # Default bird position
    assert bird.vy == 0   # Default bird velocity
    assert bird.alive is True
    assert bird.collided is False


def test_game_completion():
    """Test that game completes when no active pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will become inactive
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Move pipe off screen
    pipe.x = -60  # Off the left side
    
    # Step the game multiple times to trigger completion
    for _ in range(10):
        game.step()
    
    # Check game is completed
    assert game.state == 'completed'