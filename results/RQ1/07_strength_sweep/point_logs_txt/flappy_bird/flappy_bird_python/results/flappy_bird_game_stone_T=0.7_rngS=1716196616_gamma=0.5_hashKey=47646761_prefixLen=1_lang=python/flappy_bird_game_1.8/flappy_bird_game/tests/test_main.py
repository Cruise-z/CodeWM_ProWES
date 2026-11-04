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
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that flap applies the correct impulse to bird velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that gravity correctly increases bird velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test that bird position updates correctly with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test that bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test that bird reset restores initial state."""
    bird = Bird(x=100, y=300, width=30, height=20)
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
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that pipe moves horizontally by specified distance."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test that pipe gap bounds are calculated correctly."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test that pipe body regions are calculated correctly."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 200  # bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_bird_hits_boundary_top():
    """Test that bird collision with top boundary is detected."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    bird = Bird(x=100, y=0, width=30, height=20)
    world_height = 600
    
    result = bird_hits_boundary(bird, world_height)
    
    assert result is True


def test_collision_bird_hits_boundary_bottom():
    """Test that bird collision with bottom boundary is detected."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    bird = Bird(x=100, y=600, width=30, height=20)
    world_height = 600
    
    result = bird_hits_boundary(bird, world_height)
    
    assert result is True


def test_collision_bird_not_hits_boundary():
    """Test that bird not hitting boundary returns False."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    bird = Bird(x=100, y=300, width=30, height=20)
    world_height = 600
    
    result = bird_hits_boundary(bird, world_height)
    
    assert result is False


def test_collision_rects_intersect():
    """Test rectangle intersection detection."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles that intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles that don't intersect
    rect3 = (0, 0, 5, 5)
    rect4 = (10, 10, 15, 15)
    assert rects_intersect(rect3, rect4) is False
    
    # Rectangles touching edges
    rect5 = (0, 0, 5, 5)
    rect6 = (5, 0, 10, 5)
    assert rects_intersect(rect5, rect6) is True


def test_collision_bird_hits_pipe_upper():
    """Test that bird collision with upper pipe is detected."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320, y=100, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    result = bird_hits_pipe(bird, pipe, world_height)
    
    assert result is True


def test_collision_bird_hits_pipe_lower():
    """Test that bird collision with lower pipe is detected."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320, y=400, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    result = bird_hits_pipe(bird, pipe, world_height)
    
    assert result is True


def test_collision_bird_not_hits_pipe():
    """Test that bird not hitting pipe returns False."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    result = bird_hits_pipe(bird, pipe, world_height)
    
    assert result is False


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
    """Test that pipe is added correctly to game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game step without collisions or scoring."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    initial_score = game.score
    initial_state = game.state
    initial_bird_y = game.bird.y
    
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    # Score shouldn't change
    assert game.score == initial_score
    # Game should still be running
    assert game.state == initial_state


def test_game_step_with_collision():
    """Test game step when bird collides with ground."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to ground level
    game.bird.y = 580
    
    game.step()
    
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_flap():
    """Test that flap works correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_velocity = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_scoring():
    """Test that score increases when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe's trailing edge
    game.bird.x = 360
    
    # Step until pipe is passed
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test that game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Modify game state
    game.bird.y = 500
    game.bird.alive = False
    game.score = 5
    game.state = "game_over"
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    game.reset()
    
    # Check that everything is reset
    assert game.bird.y == 300  # Default bird y position
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0


def test_game_completion():
    """Test that game completes when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add and remove a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    pipe.active = False  # Deactivate pipe
    
    game.step()
    
    assert game.state == "completed"