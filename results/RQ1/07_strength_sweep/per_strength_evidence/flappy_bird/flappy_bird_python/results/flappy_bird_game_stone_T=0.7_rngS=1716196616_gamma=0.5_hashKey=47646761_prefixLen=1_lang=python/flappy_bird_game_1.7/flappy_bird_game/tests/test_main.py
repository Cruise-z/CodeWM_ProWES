"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Store initial velocity
    initial_velocity = bird.vy
    
    # Apply flap
    bird.flap()
    
    # Check that velocity changed by flap_impulse
    expected_velocity = initial_velocity - bird.flap_impulse
    assert bird.vy == expected_velocity


def test_bird_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity with a given value
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Check that velocity increased by gravity
    assert bird.vy == gravity


def test_bird_update_position():
    """Test that Bird updates position correctly based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Set a velocity
    bird.vy = 5.0
    
    # Store initial position
    initial_y = bird.y
    
    # Update position
    bird.update_position()
    
    # Check that position changed by velocity
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test that Bird reset restores initial state."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Change some properties
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    # Check that properties are restored
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe moves horizontally correctly."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Move pipe
    dx = 3.0
    pipe.move(dx)
    
    # Check that x position changed correctly
    assert pipe.x == 300.0 - dx


def test_pipe_gap_bounds():
    """Test that Pipe gap bounds calculation is correct."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe body regions calculation is correct."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 125.0  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 375.0  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_rects_intersect():
    """Test that rectangle intersection works correctly."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Touching edges (should not intersect)
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test that bird boundary collision detection works."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird above top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test that bird-pipe collision detection works."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create bird and pipe
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=90.0, width=60, gap_y=200, gap_size=150)
    
    # Bird should hit the pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird away from pipe
    bird.x = 200.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test that Game can add pipes correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Check that pipe was added
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test that Game steps correctly without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Store initial state
    initial_score = game.score
    initial_bird_y = game.bird.y
    
    # Step the game
    game.step()
    
    # Check that bird fell due to gravity
    assert game.bird.y > initial_bird_y
    
    # Check that score hasn't changed
    assert game.score == initial_score
    
    # Check that pipe moved
    assert game.pipes[0].x < 300


def test_game_flap():
    """Test that Game flap correctly applies impulse to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Store initial velocity
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Check that bird velocity changed
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_bird_collision_with_boundary():
    """Test that Game detects bird collision with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird outside of boundaries
    game.bird.y = 700  # Below the world height
    
    # Step the game
    game.step()
    
    # Check that game is over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_bird_collision_with_pipe():
    """Test that Game detects bird collision with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will collide with bird
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 300
    
    # Step the game
    game.step()
    
    # Check that game is over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test that Game scores correctly when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 150  # Past the pipe's x position
    
    # Step the game
    game.step()
    
    # Check that score increased
    assert game.score == 1


def test_game_reset():
    """Test that Game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    game.bird.x = 150
    game.step()  # This should score
    
    # Store current state
    original_score = game.score
    original_bird_x = game.bird.x
    
    # Reset the game
    game.reset()
    
    # Check that state is reset
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0  # Default bird position
    assert game.bird.vy == 0.0   # Default bird velocity
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test that Game get_state returns correct information."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    game.bird.x = 150
    game.step()  # This should score
    
    state = game.get_state()
    
    assert state["score"] == 1
    assert state["state"] == "running"
    assert state["bird"]["x"] == game.bird.x
    assert state["bird"]["y"] == game.bird.y
    assert state["bird"]["vy"] == game.bird.vy
    assert len(state["pipes"]) == 1
    assert state["pipes"][0]["x"] == 100
    assert state["pipes"][0]["gap_y"] == 300