"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game mechanics
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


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
    """Test that flap applies the correct impulse to bird velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Flap should change velocity by the flap impulse
    expected_velocity = initial_velocity - bird.flap_impulse
    assert bird.vy == expected_velocity


def test_bird_apply_gravity():
    """Test that gravity is applied correctly to bird velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    expected_velocity = initial_velocity + gravity
    assert bird.vy == expected_velocity


def test_bird_update_position():
    """Test that bird position updates correctly with velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    bird.update_position()
    
    # Position should update by velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test that bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test that bird reset restores initial conditions."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Change some properties
    bird.x = 200
    bird.y = 400
    bird.vy = 5
    bird.alive = False
    
    bird.reset(x=150, y=350)
    
    assert bird.x == 150
    assert bird.y == 350
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that pipe moves horizontally correctly."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    dx = 3.0
    pipe.move(dx)
    
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test that pipe gap bounds are calculated correctly."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test that pipe body regions are calculated correctly."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 125  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Touching rectangles (should not intersect)
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create a pipe
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird above upper pipe
    bird = Bird(x=320, y=100, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird below lower pipe
    bird = Bird(x=320, y=400, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird within pipe gap
    bird = Bird(x=320, y=200, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird collides with upper pipe
    bird = Bird(x=330, y=120, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=330, y=370, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_score = game.score
    initial_state = game.state
    
    game.step()
    
    # Should not change score or state
    assert game.score == initial_score
    assert game.state == initial_state


def test_game_step_with_single_pipe():
    """Test game step with one pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    assert game.state == "running"
    assert game.score == 0
    
    # Step once
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x == 300 - game.pipe_speed
    
    # Bird should fall due to gravity
    assert game.bird.vy > 0
    assert game.bird.y > 300  # Initial y position


def test_game_flap():
    """Test that flap works correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_velocity = game.bird.vy
    
    game.flap()
    
    # Bird velocity should change due to flap
    assert game.bird.vy != initial_velocity


def test_game_scoring():
    """Test that scoring works correctly when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move pipe so bird can pass it
    game.pipes[0].x = 100  # Position where bird can pass through
    
    # Make bird fly up to pass the pipe
    game.bird.y = 100
    game.bird.vy = -5  # Fly upward
    
    # Step until bird passes the pipe
    while game.bird.x < 160:  # After passing the pipe
        game.step()
    
    # Score should be incremented
    assert game.score == 1


def test_game_collision_detection():
    """Test that game detects collisions correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 300
    game.bird.y = 100  # Above upper pipe
    
    # Step until collision
    while game.state == "running":
        game.step()
    
    # Game should be over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_reset():
    """Test that game reset works correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 350  # Position bird to pass the pipe
    game.bird.y = 200
    game.bird.vy = 0
    
    # Step to score
    game.step()
    
    # Verify game has changed
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset the game
    game.reset()
    
    # Game should return to initial state
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == "running"
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0


def test_game_get_state():
    """Test that get_state returns correct dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    assert isinstance(state, dict)
    assert "score" in state
    assert "state" in state
    assert state["score"] == 0
    assert state["state"] == "running"


def test_game_completion_when_no_active_pipes():
    """Test that game completes when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move pipe off screen
    game.pipes[0].x = -100
    
    # Step until pipe becomes inactive
    game.step()
    
    # Game should be completed since no active pipes
    assert game.state == "completed"