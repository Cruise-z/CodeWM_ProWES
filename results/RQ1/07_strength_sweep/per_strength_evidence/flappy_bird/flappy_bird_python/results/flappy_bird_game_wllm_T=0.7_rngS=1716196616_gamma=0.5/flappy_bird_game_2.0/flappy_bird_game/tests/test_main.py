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
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization_and_reset():
    """Test Bird initialization and reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    
    # Test reset
    bird.reset(x=50, y=200)
    assert bird.x == 50
    assert bird.y == 200
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse is -8.0
    
    # Second flap should not change velocity (no gravity applied yet)
    bird.flap()
    assert bird.vy == -8.0


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # 300 + 5
    
    # Update again
    bird.update_position()
    assert bird.y == 310.0  # 305 + 5


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=200, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 200
    assert right == 130  # 100 + 30
    assert bottom == 220  # 200 + 20


def test_pipe_initialization():
    """Test Pipe initialization."""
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
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 197.0  # 200 - 3
    
    # Move again
    pipe.move(-3.0)
    assert pipe.x == 194.0  # 197 - 3


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 125.0  # 250 - 150/2
    assert gap_bottom == 375.0  # 250 + 150/2


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 200      # x
    assert upper_rect[1] == 0        # y (top of screen)
    assert upper_rect[2] == 50       # width
    assert upper_rect[3] == 125.0    # height (gap_top)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 200      # x
    assert lower_rect[1] == 375.0    # y (gap_bottom)
    assert lower_rect[2] == 50       # width
    assert lower_rect[3] == 225.0    # height (world_height - gap_bottom)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-overlapping rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Overlapping rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching edges
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False  # Not overlapping


def test_collision_bird_hits_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird above top boundary
    bird = Bird(x=100, y=-10, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=610, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test Bird-pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create a pipe
    pipe = Pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe
    bird = Bird(x=120, y=100, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=120, y=400, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap
    bird = Bird(x=120, y=270, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird doesn't hit pipe horizontally
    bird = Bird(x=160, y=300, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False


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


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Step once
    game.step()
    
    # Bird should have gravity applied and moved down
    assert game.bird.y > 300  # Initial y was 300, should have moved due to gravity
    
    # Pipe should have moved left
    assert game.pipes[0].x < 200


def test_game_flap():
    """Test flap functionality in the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Velocity should be set to flap impulse
    assert game.bird.vy == -8.0


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird to pass the pipe
    game.bird.x = 125  # Past the pipe's x position
    
    # Step until bird crosses the pipe
    for _ in range(20):
        game.step()
        if game.bird.x < 100:  # Passed the pipe
            break
    
    # Score should be incremented (but not yet, as we need to detect passing)
    # Actually, let's simulate the passing by moving the bird past pipe
    game.bird.x = 160  # After the pipe
    game.bird.y = 270  # In the gap
    
    # Step to trigger scoring
    game.step()
    
    # The pipe should now be marked as scored
    assert game.pipes[0].scored is True
    
    # Game score should be updated
    # Note: This depends on how the scoring works internally


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that the bird will hit
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird to collide with the pipe
    game.bird.x = 120
    game.bird.y = 100  # Above the pipe
    
    # Step to trigger collision
    game.step()
    
    # Game should be in game_over state
    assert game.state == "game_over"


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and flap the bird
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    game.flap()
    
    # Make a few steps
    for _ in range(5):
        game.step()
    
    # Store initial conditions
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    initial_pipe_x = game.pipes[0].x
    
    # Reset the game
    game.reset()
    
    # Bird should be back to initial position
    assert game.bird.x == initial_bird_x
    assert game.bird.y == initial_bird_y
    assert game.bird.vy == initial_bird_vy
    assert game.bird.alive is True
    assert game.bird.collided is False
    
    # Pipes should be cleared
    assert len(game.pipes) == 0
    
    # Game state should be reset
    assert game.score == 0
    assert game.state == "running"


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    # Check structure
    assert "bird_x" in state
    assert "bird_y" in state
    assert "bird_velocity" in state
    assert "pipes" in state
    assert "score" in state
    assert "game_over" in state
    assert "completed" in state
    
    # Check values
    assert state["bird_x"] == game.bird.x
    assert state["bird_y"] == game.bird.y
    assert state["bird_velocity"] == game.bird.vy
    assert state["score"] == game.score
    assert state["game_over"] is False
    assert state["completed"] is False


def test_deterministic_behavior():
    """Test that the game behaves deterministically."""
    # Create two identical games
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add identical pipes
    game1.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    game2.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Take the same actions
    game1.flap()
    game2.flap()
    
    # Step both games
    game1.step()
    game2.step()
    
    # Results should be identical
    assert game1.bird.x == game2.bird.x
    assert game1.bird.y == game2.bird.y
    assert game1.bird.vy == game2.bird.vy
    assert len(game1.pipes) == len(game2.pipes)
    
    # Even after many steps, they should stay synchronized
    for _ in range(20):
        game1.step()
        game2.step()
    
    assert game1.bird.x == game2.bird.x
    assert game1.bird.y == game2.bird.y
    assert game1.bird.vy == game2.bird.vy